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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadVehicle.StadVehDriverIllegalSumDO;
import top.rangming.nrv.module.nrv.admin.service.stadVehicle.StadVehDriverIllegalSumService;

@Tag(name = "管理后台 - 非法驾驶员数和车辆数统计")
@RestController
@RequestMapping("/nrv/stad-veh-driver-illegal-sum")
@Validated
public class StadVehDriverIllegalSumController {

    @Resource
    private StadVehDriverIllegalSumService stadVehDriverIllegalSumService;

    @PostMapping("/create")
    @Operation(summary = "创建非法驾驶员数和车辆数统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-veh-driver-illegal-sum:create')")
    public CommonResult<Integer> createStadVehDriverIllegalSum(@Valid @RequestBody StadVehDriverIllegalSumSaveReqVO createReqVO) {
        return success(stadVehDriverIllegalSumService.createStadVehDriverIllegalSum(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新非法驾驶员数和车辆数统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-veh-driver-illegal-sum:update')")
    public CommonResult<Boolean> updateStadVehDriverIllegalSum(@Valid @RequestBody StadVehDriverIllegalSumSaveReqVO updateReqVO) {
        stadVehDriverIllegalSumService.updateStadVehDriverIllegalSum(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除非法驾驶员数和车辆数统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-veh-driver-illegal-sum:delete')")
    public CommonResult<Boolean> deleteStadVehDriverIllegalSum(@RequestParam("id") Integer id) {
        stadVehDriverIllegalSumService.deleteStadVehDriverIllegalSum(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得非法驾驶员数和车辆数统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-veh-driver-illegal-sum:query')")
    @PermitAll
    public CommonResult<StadVehDriverIllegalSumRespVO> getStadVehDriverIllegalSum(@RequestParam("id") Integer id) {
        StadVehDriverIllegalSumDO stadVehDriverIllegalSum = stadVehDriverIllegalSumService.getStadVehDriverIllegalSum(id);
        return success(BeanUtils.toBean(stadVehDriverIllegalSum, StadVehDriverIllegalSumRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得非法驾驶员数和车辆数统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-veh-driver-illegal-sum:query')")
    @PermitAll
    public CommonResult<PageResult<StadVehDriverIllegalSumRespVO>> getStadVehDriverIllegalSumPage(@Valid StadVehDriverIllegalSumPageReqVO pageReqVO) {
        PageResult<StadVehDriverIllegalSumDO> pageResult = stadVehDriverIllegalSumService.getStadVehDriverIllegalSumPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadVehDriverIllegalSumRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出非法驾驶员数和车辆数统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-veh-driver-illegal-sum:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadVehDriverIllegalSumExcel(@Valid StadVehDriverIllegalSumPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadVehDriverIllegalSumDO> list = stadVehDriverIllegalSumService.getStadVehDriverIllegalSumPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "非法驾驶员数和车辆数统计.xls", "数据", StadVehDriverIllegalSumRespVO.class,
                        BeanUtils.toBean(list, StadVehDriverIllegalSumRespVO.class));
    }

}