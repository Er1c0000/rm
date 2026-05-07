package top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.info.vehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.info.vehicle.VehicleInfoDO;
import top.rangming.nrv.module.nrv.admin.service.info.VehicleInfoService;

@Tag(name = "管理后台 - 网约车车辆基本信息")
@RestController
@RequestMapping("/nrv/vehicle-info")
@Validated
public class VehicleInfoController {

    @Resource
    private VehicleInfoService vehicleInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建网约车车辆基本信息")
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:create')")
    
    public CommonResult<Long> createVehicleInfo(@Valid @RequestBody VehicleInfoSaveReqVO createReqVO) {
        return success(vehicleInfoService.createVehicleInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新网约车车辆基本信息")
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:update')")
    
    public CommonResult<Boolean> updateVehicleInfo(@Valid @RequestBody VehicleInfoSaveReqVO updateReqVO) {
        vehicleInfoService.updateVehicleInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除网约车车辆基本信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:delete')")
    
    public CommonResult<Boolean> deleteVehicleInfo(@RequestParam("id") Long id) {
        vehicleInfoService.deleteVehicleInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得网约车车辆基本信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:query')")
    
    public CommonResult<VehicleInfoRespVO> getVehicleInfo(@RequestParam("id") Long id) {
        VehicleInfoDO vehicleInfo = vehicleInfoService.getVehicleInfo(id);
        return success(BeanUtils.toBean(vehicleInfo, VehicleInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得网约车车辆基本信息分页")
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:query')")
    
    public CommonResult<PageResult<VehicleInfoRespVO>> getVehicleInfoPage(@Valid VehicleInfoPageReqVO pageReqVO) {
        PageResult<VehicleInfoDO> pageResult = vehicleInfoService.getVehicleInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VehicleInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出网约车车辆基本信息 Excel")
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    
    public void exportVehicleInfoExcel(@Valid VehicleInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VehicleInfoDO> list = vehicleInfoService.getVehicleInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "网约车车辆基本信息.xls", "数据", VehicleInfoRespVO.class,
                        BeanUtils.toBean(list, VehicleInfoRespVO.class));
    }


    //车辆基本信息详情页
    @GetMapping("/base-detail")
    @Operation(summary = "获得网约车车辆基本信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:query')")
    
    public CommonResult<DetailBaseVO> getBaseDetail(@RequestParam("companyId") String id, @RequestParam("vehicleNo") String no) {

        DetailBaseVO detailBase=vehicleInfoService.getDB(id, no);
        return success(detailBase);
    }
    //车辆基本信息详情页
    @GetMapping("/insurance-detail")
    @Operation(summary = "获得网约车保险信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:query')")
    
    public CommonResult<List<DetailInsuranceVO>> getInsDetail(@RequestParam("companyId") String id, @RequestParam("vehicleNo") String no) {

        List<DetailInsuranceVO> li=vehicleInfoService.getDI(id, no);
        return success(li);
    }

    //车辆基本信息详情页
    @GetMapping("/mile-detail")
    @Operation(summary = "获得网约车里程信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('base:vehicle-info:query')")
    
    public CommonResult<List<DetailMileVO>> getMileDetail(@RequestParam("companyId") String id, @RequestParam("vehicleNo") String no) {

        List<DetailMileVO> li=vehicleInfoService.getDM(id, no);
        return success(li);
    }


}