package top.rangming.nrv.module.nrv.admin.controller.admin.contrast;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.nrv.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.nrv.framework.common.pojo.CommonResult;
import top.rangming.nrv.framework.common.pojo.PageParam;
import top.rangming.nrv.framework.common.pojo.PageResult;
import top.rangming.nrv.framework.common.util.object.BeanUtils;
import top.rangming.nrv.framework.excel.core.util.ExcelUtils;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicensePageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicenseRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.DriverCompareLicenseSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.DriverCompareLicenseDO;
import top.rangming.nrv.module.nrv.admin.service.contrast.DriverCompareLicenseService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 司机有无资格证统计")
@RestController
@RequestMapping("/nrv/driver-compare-license")
@Validated
public class DriverCompareLicenseController {

    @Resource
    private DriverCompareLicenseService driverCompareLicenseService;

    @PostMapping("/create")
    @Operation(summary = "创建司机有无资格证统计")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-license:create')")
    public CommonResult<Long> createDriverCompareLicense(@Valid @RequestBody DriverCompareLicenseSaveReqVO createReqVO) {
        return success(driverCompareLicenseService.createDriverCompareLicense(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新司机有无资格证统计")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-license:update')")
    public CommonResult<Boolean> updateDriverCompareLicense(@Valid @RequestBody DriverCompareLicenseSaveReqVO updateReqVO) {
        driverCompareLicenseService.updateDriverCompareLicense(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除司机有无资格证统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-license:delete')")
    public CommonResult<Boolean> deleteDriverCompareLicense(@RequestParam("id") Long id) {
        driverCompareLicenseService.deleteDriverCompareLicense(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得司机有无资格证统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-license:query')")
    public CommonResult<DriverCompareLicenseRespVO> getDriverCompareLicense(@RequestParam("id") Long id) {
        DriverCompareLicenseDO driverCompareLicense = driverCompareLicenseService.getDriverCompareLicense(id);
        return success(BeanUtils.toBean(driverCompareLicense, DriverCompareLicenseRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得司机有无资格证统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-license:query')")
    @PermitAll
    public CommonResult<PageResult<DriverCompareLicenseRespVO>> getDriverCompareLicensePage(@Valid DriverCompareLicensePageReqVO pageReqVO) {
        PageResult<DriverCompareLicenseDO> pageResult = driverCompareLicenseService.getDriverCompareLicensePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DriverCompareLicenseRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出司机有无资格证统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-license:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportDriverCompareLicenseExcel(@Valid DriverCompareLicensePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DriverCompareLicenseDO> list = driverCompareLicenseService.getDriverCompareLicensePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "司机有无资格证统计.xls", "数据", DriverCompareLicenseRespVO.class,
                        BeanUtils.toBean(list, DriverCompareLicenseRespVO.class));
    }

}