package top.rangming.nrv.module.nrv.admin.controller.admin.info.driver;

import top.rangming.nrv.framework.tenant.core.aop.TenantIgnore;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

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
import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.info.driver.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.driver.DriverInfoDO;
import top.rangming.nrv.module.nrv.admin.service.info.DriverInfoService;

@Tag(name = "管理后台 - 网约车驾驶员基本信息")
@RestController
@RequestMapping("/nrv/driver-info")
@Validated
public class DriverInfoController {

    @Resource
    private DriverInfoService driverInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建网约车驾驶员基本信息")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:create')")
    
    public CommonResult<Long> createDriverInfo(@Valid @RequestBody DriverInfoSaveReqVO createReqVO) {
        return success(driverInfoService.createDriverInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新网约车驾驶员基本信息")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:update')")
    
    public CommonResult<Boolean> updateDriverInfo(@Valid @RequestBody DriverInfoSaveReqVO updateReqVO) {
        driverInfoService.updateDriverInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除网约车驾驶员基本信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('Info:driver-info:delete')")
    
    public CommonResult<Boolean> deleteDriverInfo(@RequestParam("id") Long id) {
        driverInfoService.deleteDriverInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得网约车驾驶员基本信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:query')")
    
    public CommonResult<DriverInfoRespVO> getDriverInfo(@RequestParam("id") Long id) {
        DriverInfoDO driverInfo = driverInfoService.getDriverInfo(id);
        return success(BeanUtils.toBean(driverInfo, DriverInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得网约车驾驶员基本信息分页")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:query')")
    
    public CommonResult<PageResult<DriverInfoRespVO>> getDriverInfoPage(@Valid DriverInfoPageReqVO pageReqVO) {
        PageResult<DriverInfoDO> pageResult = driverInfoService.getDriverInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, DriverInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出网约车驾驶员基本信息 Excel")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    
    public void exportDriverInfoExcel(@Valid DriverInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<DriverInfoDO> list = driverInfoService.getDriverInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "网约车驾驶员基本信息.xls", "数据", DriverInfoRespVO.class,
                        BeanUtils.toBean(list, DriverInfoRespVO.class));
    }

    @GetMapping("/base-detail")
    @Operation(summary = "网约车驾驶员基本信息")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:query')")
    
    public CommonResult<DriverInfoDetailRespVO> getDriverDetail(@RequestParam("companyId") String companyId,
                                                                @RequestParam("licenseId") String licenseId) {
        DriverInfoDetailRespVO driverDetail = driverInfoService.getDriverDetail(companyId, licenseId);
        return success(driverDetail);
    }

    @GetMapping("/app-detail")
    @Operation(summary = "网约车驾驶员APP基本信息")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:query')")
    
    public CommonResult<DriverAppInfoRespVO> getDriverAppDetail(@RequestParam("companyId") String companyId,
                                                                @RequestParam("licenseId") String licenseId) {
        DriverAppInfoRespVO driverDetail = driverInfoService.getDriverAppInfo(companyId, licenseId);
        return success(driverDetail);
    }

    @GetMapping("/educate-detail")
    @Operation(summary = "网约车驾驶员培训基本信息")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:query')")
    
    public CommonResult<List<DriverEducateInfoRespVO>> getDriverEducateDetail(@RequestParam("companyId") String companyId,
                                                                              @RequestParam("licenseId") String licenseId) {
        return success(driverInfoService.getDriverEducateInfo(companyId, licenseId));
    }

    @GetMapping("/stat-detail")
    @Operation(summary = "网约车驾驶员统计信息")
    @PreAuthorize("@ss.hasPermission('Info:driver-info:query')")
    
    public CommonResult<List<DriverStatInfoRespVO>> getDriverStatDetail(@RequestParam("companyId") String companyId,
                                                                        @RequestParam("licenseId") String licenseId) {
        return success(driverInfoService.getDriverStatInfo(companyId, licenseId));
    }

}