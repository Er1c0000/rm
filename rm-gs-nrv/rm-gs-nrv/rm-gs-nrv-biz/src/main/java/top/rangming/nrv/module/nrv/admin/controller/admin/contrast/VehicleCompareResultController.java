package top.rangming.nrv.module.nrv.admin.controller.admin.contrast;

import com.fasterxml.jackson.core.JsonProcessingException;
import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.annotation.security.PermitAll;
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

import top.rangming.nrv.module.nrv.admin.controller.admin.contrast.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.contrast.VehicleCompareResultDO;
import top.rangming.nrv.module.nrv.admin.service.contrast.VehicleCompareResultService;

@Tag(name = "管理后台 - 车辆信息比对结果")
@RestController
@RequestMapping("/nrv/vehicle-compare-result")
@Validated
public class VehicleCompareResultController {

    @Resource
    private VehicleCompareResultService vehicleCompareResultService;

    @PostMapping("/create")
    @Operation(summary = "创建车辆信息比对结果")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-result:create')")
    public CommonResult<Long> createVehicleCompareResult(@Valid @RequestBody VehicleCompareResultSaveReqVO createReqVO) {
        return success(vehicleCompareResultService.createVehicleCompareResult(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新车辆信息比对结果")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-result:update')")
    public CommonResult<Boolean> updateVehicleCompareResult(@Valid @RequestBody VehicleCompareResultSaveReqVO updateReqVO) {
        vehicleCompareResultService.updateVehicleCompareResult(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除车辆信息比对结果")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-result:delete')")
    public CommonResult<Boolean> deleteVehicleCompareResult(@RequestParam("id") Long id) {
        vehicleCompareResultService.deleteVehicleCompareResult(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得车辆信息比对结果")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-result:query')")
    public CommonResult<VehicleCompareResultRespVO> getVehicleCompareResult(@RequestParam("id") Long id) throws JsonProcessingException {
        VehicleCompareResultDO vehicleCompareResult = vehicleCompareResultService.getVehicleCompareResult(id);
        return success(BeanUtils.toBean(vehicleCompareResult, VehicleCompareResultRespVO.class));
    }

    @GetMapping("/get-diff-by-no")
    @Operation(summary = "获得车辆信息比对结果")
    @Parameter(name = "vehicleNo", description = "车牌号", required = true, example = "吉B008B4")
//    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-result:query')")
    @PermitAll
    public CommonResult<VehicleCompareResultRespVO> getVehicleCompareResultByNo(@RequestParam("vehicleNo") String vehicleNo) throws JsonProcessingException {
        VehicleCompareResultDO vehicleCompareResult = vehicleCompareResultService.getVehicleCompareResultByNo(vehicleNo);
        return success(BeanUtils.toBean(vehicleCompareResult, VehicleCompareResultRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得车辆信息比对结果分页")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-result:query')")
    public CommonResult<PageResult<VehicleCompareResultRespVO>> getVehicleCompareResultPage(@Valid VehicleCompareResultPageReqVO pageReqVO) {
        PageResult<VehicleCompareResultDO> pageResult = vehicleCompareResultService.getVehicleCompareResultPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, VehicleCompareResultRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出车辆信息比对结果 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:vehicle-compare-result:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportVehicleCompareResultExcel(@Valid VehicleCompareResultPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<VehicleCompareResultDO> list = vehicleCompareResultService.getVehicleCompareResultPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "车辆信息比对结果.xls", "数据", VehicleCompareResultRespVO.class,
                        BeanUtils.toBean(list, VehicleCompareResultRespVO.class));
    }

    @GetMapping("/group-by-area")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:query')")
    public CommonResult<List<Map<String, Object>>> getGroupByArea() {
        List<Map<String, Object>> result = vehicleCompareResultService.groupByAreaCount();
        return success(result);
    }

    @GetMapping("/warning")
    @PreAuthorize("@ss.hasPermission('nrv:driver-compare-result:query')")
//    @PermitAll
    public CommonResult<List<Map<String, Object>>> getWarning(@RequestParam String type) {
        List<Map<String, Object>> result = vehicleCompareResultService.getWarning(type);
        return success(result);
    }

}