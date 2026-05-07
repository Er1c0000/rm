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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadAdl.StadAdlVehicleBrandDO;
import top.rangming.nrv.module.nrv.admin.service.stadAdl.StadAdlVehicleBrandService;

@Tag(name = "管理后台 - 新增审批车辆品牌数量")
@RestController
@RequestMapping("/nrv/stad-adl-vehicle-brand")
@Validated
public class StadAdlVehicleBrandController {

    @Resource
    private StadAdlVehicleBrandService stadAdlVehicleBrandService;

    @PostMapping("/create")
    @Operation(summary = "创建新增审批车辆品牌数量")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-vehicle-brand:create')")
    public CommonResult<Integer> createStadAdlVehicleBrand(@Valid @RequestBody StadAdlVehicleBrandSaveReqVO createReqVO) {
        return success(stadAdlVehicleBrandService.createStadAdlVehicleBrand(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新新增审批车辆品牌数量")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-vehicle-brand:update')")
    public CommonResult<Boolean> updateStadAdlVehicleBrand(@Valid @RequestBody StadAdlVehicleBrandSaveReqVO updateReqVO) {
        stadAdlVehicleBrandService.updateStadAdlVehicleBrand(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除新增审批车辆品牌数量")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-vehicle-brand:delete')")
    public CommonResult<Boolean> deleteStadAdlVehicleBrand(@RequestParam("id") Integer id) {
        stadAdlVehicleBrandService.deleteStadAdlVehicleBrand(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得新增审批车辆品牌数量")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-vehicle-brand:query')")
    @PermitAll
    public CommonResult<StadAdlVehicleBrandRespVO> getStadAdlVehicleBrand(@RequestParam("id") Integer id) {
        StadAdlVehicleBrandDO stadAdlVehicleBrand = stadAdlVehicleBrandService.getStadAdlVehicleBrand(id);
        return success(BeanUtils.toBean(stadAdlVehicleBrand, StadAdlVehicleBrandRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得新增审批车辆品牌数量分页")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-vehicle-brand:query')")
    @PermitAll
    public CommonResult<PageResult<StadAdlVehicleBrandRespVO>> getStadAdlVehicleBrandPage(@Valid StadAdlVehicleBrandPageReqVO pageReqVO) {
        PageResult<StadAdlVehicleBrandDO> pageResult = stadAdlVehicleBrandService.getStadAdlVehicleBrandPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadAdlVehicleBrandRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出新增审批车辆品牌数量 Excel")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-adl-vehicle-brand:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadAdlVehicleBrandExcel(@Valid StadAdlVehicleBrandPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadAdlVehicleBrandDO> list = stadAdlVehicleBrandService.getStadAdlVehicleBrandPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "新增审批车辆品牌数量.xls", "数据", StadAdlVehicleBrandRespVO.class,
                        BeanUtils.toBean(list, StadAdlVehicleBrandRespVO.class));
    }

}