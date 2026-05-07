package top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle;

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
import static top.rangming.nrv.framework.apilog.core.enums.OperateTypeEnum.*;

import top.rangming.nrv.module.nrv.admin.controller.admin.stadVehicle.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehicleDriverCountDO;
import top.rangming.nrv.module.nrv.admin.service.stadVehicle.StadVehicleDriverCountService;

@Tag(name = "管理后台 - 接单车辆及驾驶员数量统计")
@RestController
@RequestMapping("/nrv/stad-vehicle-driver-count")
@Validated
public class StadVehicleDriverCountController {

    @Resource
    private StadVehicleDriverCountService stadVehicleDriverCountService;

    @PostMapping("/create")
    @Operation(summary = "创建接单车辆及驾驶员数量统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-driver-count:create')")
    public CommonResult<Integer> createStadVehicleDriverCount(@Valid @RequestBody StadVehicleDriverCountSaveReqVO createReqVO) {
        return success(stadVehicleDriverCountService.createStadVehicleDriverCount(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新接单车辆及驾驶员数量统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-driver-count:update')")
    public CommonResult<Boolean> updateStadVehicleDriverCount(@Valid @RequestBody StadVehicleDriverCountSaveReqVO updateReqVO) {
        stadVehicleDriverCountService.updateStadVehicleDriverCount(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除接单车辆及驾驶员数量统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-driver-count:delete')")
    public CommonResult<Boolean> deleteStadVehicleDriverCount(@RequestParam("id") Integer id) {
        stadVehicleDriverCountService.deleteStadVehicleDriverCount(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得接单车辆及驾驶员数量统计")
//    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PermitAll
    public CommonResult<StadVehicleDriverCountRespVO> getStadVehicleDriverCount(@RequestParam("id") Integer id) {
        StadVehicleDriverCountDO stadVehicleDriverCount = stadVehicleDriverCountService.getStadVehicleDriverCount(id);
        return success(BeanUtils.toBean(stadVehicleDriverCount, StadVehicleDriverCountRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得接单车辆及驾驶员数量统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-driver-count:query')")
    @PermitAll
    public CommonResult<PageResult<StadVehicleDriverCountRespVO>> getStadVehicleDriverCountPage(@Valid StadVehicleDriverCountPageReqVO pageReqVO) {
        PageResult<StadVehicleDriverCountDO> pageResult = stadVehicleDriverCountService.getStadVehicleDriverCountPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadVehicleDriverCountRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出接单车辆及驾驶员数量统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-vehicle-driver-count:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadVehicleDriverCountExcel(@Valid StadVehicleDriverCountPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadVehicleDriverCountDO> list = stadVehicleDriverCountService.getStadVehicleDriverCountPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "接单车辆及驾驶员数量统计.xls", "数据", StadVehicleDriverCountRespVO.class,
                        BeanUtils.toBean(list, StadVehicleDriverCountRespVO.class));
    }

}