package top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;
import javax.validation.constraints.*;
import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

import top.rangming.nrv.framework.excel.core.util.ExcelUtils;

import top.rangming.nrv.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo.DriverPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo.DriverRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.drivercredit.vo.DriverSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.drivercredit.DriverDO;
import top.rangming.nrv.module.nrv.admin.service.drivercredit.DriverService;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;


/**
 * 驾驶员信誉信息controller
 *
 * @author rena
 */
@Tag(name = "管理后台 - 驾驶员信誉信息")
@RestController
@RequestMapping("/nrv/driver-credit")
@Validated
public class DriverController {

    @Resource
    private DriverService driverService;

    @PostMapping("/create")
    @Operation(summary = "创建驾驶员信誉信息")
    @PreAuthorize("@ss.hasPermission('rated:driver-credit:create')")
    public CommonResult<Long> createDriver(@Valid @RequestBody DriverSaveReqVO createReqVO) {
        return success(driverService.createDriver(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新驾驶员信誉信息")
    @PreAuthorize("@ss.hasPermission('rated:driver-credit:update')")
    public CommonResult<Boolean> updateDriver(@Valid @RequestBody DriverSaveReqVO updateReqVO) {
        driverService.updateDriver(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除驾驶员信誉信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rated:driver-credit:delete')")
    public CommonResult<Boolean> deleteDriver(@RequestParam("id") Long id) {
        driverService.deleteDriver(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得驾驶员信誉信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rated:driver-credit:query')")
    public CommonResult<DriverRespVO> getDriver(@RequestParam("id") Long id) {
        DriverDO driver = driverService.getDriver(id);
        return success(BeanUtils.toBean(driver, DriverRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾驶员信誉信息分页")
    @PreAuthorize("@ss.hasPermission('rated:driver-credit:query')")
    public CommonResult<PageResult<DriverRespVO>> getDriverPage(@Valid DriverPageReqVO pageReqVO) {
        PageResult<DriverDO> pageResult = driverService.getDriverPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DriverRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出驾驶员信誉信息 Excel")
    @PreAuthorize("@ss.hasPermission('rated:driver-credit:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDriverExcel(@Valid DriverPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DriverDO> list = driverService.getDriverPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾驶员信誉信息.xls", "数据", DriverRespVO.class,
                        BeanUtils.toBean(list, DriverRespVO.class));
    }

}