package top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadAdl.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlCompanyVehicleDO;
import top.rangming.nrv.module.nrv.admin.service.stadAdl.StadAdlCompanyVehicleService;

@Tag(name = "管理后台 - 平台许可车辆数汇总")
@RestController
@RequestMapping("/nrv/stad-adl-company-vehicle")
@Validated
public class StadAdlCompanyVehicleController {

    @Resource
    private StadAdlCompanyVehicleService stadAdlCompanyVehicleService;

    @PostMapping("/create")
    @Operation(summary = "创建平台许可车辆数汇总")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-company-vehicle:create')")
    public CommonResult<Integer> createStadAdlCompanyVehicle(@Valid @RequestBody StadAdlCompanyVehicleSaveReqVO createReqVO) {
        return success(stadAdlCompanyVehicleService.createStadAdlCompanyVehicle(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新平台许可车辆数汇总")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-company-vehicle:update')")
    public CommonResult<Boolean> updateStadAdlCompanyVehicle(@Valid @RequestBody StadAdlCompanyVehicleSaveReqVO updateReqVO) {
        stadAdlCompanyVehicleService.updateStadAdlCompanyVehicle(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除平台许可车辆数汇总")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-company-vehicle:delete')")
    public CommonResult<Boolean> deleteStadAdlCompanyVehicle(@RequestParam("id") Integer id) {
        stadAdlCompanyVehicleService.deleteStadAdlCompanyVehicle(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得平台许可车辆数汇总")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-company-vehicle:query')")
    @PermitAll
    public CommonResult<StadAdlCompanyVehicleRespVO> getStadAdlCompanyVehicle(@RequestParam("id") Integer id) {
        StadAdlCompanyVehicleDO stadAdlCompanyVehicle = stadAdlCompanyVehicleService.getStadAdlCompanyVehicle(id);
        return success(BeanUtils.toBean(stadAdlCompanyVehicle, StadAdlCompanyVehicleRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得平台许可车辆数汇总分页")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-company-vehicle:query')")
    @PermitAll
    public CommonResult<PageResult<StadAdlCompanyVehicleRespVO>> getStadAdlCompanyVehiclePage(@Valid StadAdlCompanyVehiclePageReqVO pageReqVO) {
        PageResult<StadAdlCompanyVehicleDO> pageResult = stadAdlCompanyVehicleService.getStadAdlCompanyVehiclePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadAdlCompanyVehicleRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出平台许可车辆数汇总 Excel")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-company-vehicle:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadAdlCompanyVehicleExcel(@Valid StadAdlCompanyVehiclePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadAdlCompanyVehicleDO> list = stadAdlCompanyVehicleService.getStadAdlCompanyVehiclePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "平台许可车辆数汇总.xls", "数据", StadAdlCompanyVehicleRespVO.class,
                        BeanUtils.toBean(list, StadAdlCompanyVehicleRespVO.class));
    }

}