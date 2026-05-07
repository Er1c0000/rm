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
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoPageReqVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoRespVO;
import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.VehicleCompareNoSaveReqVO;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareNoDO;
import top.rangming.nrv.module.nrv.admin.service.contrast.VehicleCompareNoService;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.nrv.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 车辆信息有无统计")
@RestController
@RequestMapping("/nrv/vehicle-compare-no")
@Validated
public class VehicleCompareNoController {

    @Resource
    private VehicleCompareNoService vehicleCompareNoService;

    @PostMapping("/create")
    @Operation(summary = "创建车辆信息有无统计")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-no:create')")
    public CommonResult<Long> createVehicleCompareNo(@Valid @RequestBody VehicleCompareNoSaveReqVO createReqVO) {
        return success(vehicleCompareNoService.createVehicleCompareNo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车辆信息有无统计")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-no:update')")
    public CommonResult<Boolean> updateVehicleCompareNo(@Valid @RequestBody VehicleCompareNoSaveReqVO updateReqVO) {
        vehicleCompareNoService.updateVehicleCompareNo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车辆信息有无统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-no:delete')")
    public CommonResult<Boolean> deleteVehicleCompareNo(@RequestParam("id") Long id) {
        vehicleCompareNoService.deleteVehicleCompareNo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车辆信息有无统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-no:query')")
    public CommonResult<VehicleCompareNoRespVO> getVehicleCompareNo(@RequestParam("id") Long id) {
        VehicleCompareNoDO vehicleCompareNo = vehicleCompareNoService.getVehicleCompareNo(id);
        return success(BeanUtils.toBean(vehicleCompareNo, VehicleCompareNoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得车辆信息有无统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-no:query')")
    @PermitAll
    public CommonResult<PageResult<VehicleCompareNoRespVO>> getVehicleCompareNoPage(@Valid VehicleCompareNoPageReqVO pageReqVO) {
        PageResult<VehicleCompareNoDO> pageResult = vehicleCompareNoService.getVehicleCompareNoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VehicleCompareNoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车辆信息有无统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-no:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVehicleCompareNoExcel(@Valid VehicleCompareNoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VehicleCompareNoDO> list = vehicleCompareNoService.getVehicleCompareNoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车辆信息有无统计.xls", "数据", VehicleCompareNoRespVO.class,
                        BeanUtils.toBean(list, VehicleCompareNoRespVO.class));
    }

}