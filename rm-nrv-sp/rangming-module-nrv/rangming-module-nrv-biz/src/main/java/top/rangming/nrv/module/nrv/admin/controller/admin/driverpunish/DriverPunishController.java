package top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish;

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
import top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo.DriverPunishPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo.DriverPunishRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.driverpunish.vo.DriverPunishSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.driverpunish.DriverPunishDO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.company.CompanyInfoDO;
import top.rangming.nrv.module.nrv.admin.service.driverpunish.DriverPunishService;
import top.rangming.nrv.module.nrv.admin.service.info.CompanyInfoService;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;


@Tag(name = "管理后台 - 驾驶员处罚信息")
@RestController
@RequestMapping("/nrv/driver-punish")
@Validated
public class DriverPunishController {

    @Resource
    private DriverPunishService driverPunishService;
    @Resource
    private CompanyInfoService companyInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建驾驶员处罚信息")
    @PreAuthorize("@ss.hasPermission('rated:driver-punish:create')")
    public CommonResult<Long> createDriverPunish(@Valid @RequestBody DriverPunishSaveReqVO createReqVO) {
        return success(driverPunishService.createDriverPunish(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新驾驶员处罚信息")
    @PreAuthorize("@ss.hasPermission('rated:driver-punish:update')")
    public CommonResult<Boolean> updateDriverPunish(@Valid @RequestBody DriverPunishSaveReqVO updateReqVO) {
        driverPunishService.updateDriverPunish(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除驾驶员处罚信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('rated:driver-punish:delete')")
    public CommonResult<Boolean> deleteDriverPunish(@RequestParam("id") Long id) {
        driverPunishService.deleteDriverPunish(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得驾驶员处罚信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('rated:driver-punish:query')")
    public CommonResult<DriverPunishRespVO> getDriverPunish(@RequestParam("id") Long id) {
        DriverPunishDO driverPunish = driverPunishService.getDriverPunish(id);
        CompanyInfoDO companyInfo = companyInfoService.getCompanyInfo(driverPunish.getCompanyId());
        driverPunish.setCompanyName(companyInfo.getCompanyNameAlias());
        return success(BeanUtils.toBean(driverPunish, DriverPunishRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得驾驶员处罚信息分页")
    @PreAuthorize("@ss.hasPermission('rated:driver-punish:query')")
    @PermitAll
    public CommonResult<PageResult<DriverPunishRespVO>> getDriverPunishPage(@Valid DriverPunishPageReqVO pageReqVO) {
        PageResult<DriverPunishDO> pageResult = driverPunishService.getDriverPunishPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DriverPunishRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出驾驶员处罚信息 Excel")
    @PreAuthorize("@ss.hasPermission('rated:driver-punish:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDriverPunishExcel(@Valid DriverPunishPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DriverPunishDO> list = driverPunishService.getDriverPunishPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "驾驶员处罚信息.xls", "数据", DriverPunishRespVO.class,
                        BeanUtils.toBean(list, DriverPunishRespVO.class));
    }

}