package top.rangming.nrv.module.nrv.admin.controller.admin.stadBase;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadBase.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadBase.StadBaseVehicleBrandInfoDO;
import top.rangming.nrv.module.nrv.admin.service.stadBase.StadBaseVehicleBrandInfoService;

@Tag(name = "管理后台 - 平台车辆品牌统计分析月")
@RestController
@RequestMapping("/nrv/stad-base-vehicle-brand-info")
@Validated
public class StadBaseVehicleBrandInfoController {

    @Resource
    private StadBaseVehicleBrandInfoService stadBaseVehicleBrandInfoService;

    @PostMapping("/create")
    @Operation(summary = "创建平台车辆品牌统计分析月")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-base-vehicle-brand-info:create')")
    public CommonResult<Integer> createStadBaseVehicleBrandInfo(@Valid @RequestBody StadBaseVehicleBrandInfoSaveReqVO createReqVO) {
        return success(stadBaseVehicleBrandInfoService.createStadBaseVehicleBrandInfo(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新平台车辆品牌统计分析月")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-base-vehicle-brand-info:update')")
    public CommonResult<Boolean> updateStadBaseVehicleBrandInfo(@Valid @RequestBody StadBaseVehicleBrandInfoSaveReqVO updateReqVO) {
        stadBaseVehicleBrandInfoService.updateStadBaseVehicleBrandInfo(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除平台车辆品牌统计分析月")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-base-vehicle-brand-info:delete')")
    public CommonResult<Boolean> deleteStadBaseVehicleBrandInfo(@RequestParam("id") Integer id) {
        stadBaseVehicleBrandInfoService.deleteStadBaseVehicleBrandInfo(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得平台车辆品牌统计分析月")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-base-vehicle-brand-info:query')")
    @PermitAll
    public CommonResult<StadBaseVehicleBrandInfoRespVO> getStadBaseVehicleBrandInfo(@RequestParam("id") Integer id) {
        StadBaseVehicleBrandInfoDO stadBaseVehicleBrandInfo = stadBaseVehicleBrandInfoService.getStadBaseVehicleBrandInfo(id);
        return success(BeanUtils.toBean(stadBaseVehicleBrandInfo, StadBaseVehicleBrandInfoRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得平台车辆品牌统计分析月分页")
//    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-base-vehicle-brand-info:query')")
    @PermitAll
    public CommonResult<PageResult<StadBaseVehicleBrandInfoRespVO>> getStadBaseVehicleBrandInfoPage(@Valid StadBaseVehicleBrandInfoPageReqVO pageReqVO) {
        PageResult<StadBaseVehicleBrandInfoDO> pageResult = stadBaseVehicleBrandInfoService.getStadBaseVehicleBrandInfoPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadBaseVehicleBrandInfoRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出平台车辆品牌统计分析月 Excel")
    @PreAuthorize("@ss.hasPermission('nrv.admin:stad-base-vehicle-brand-info:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadBaseVehicleBrandInfoExcel(@Valid StadBaseVehicleBrandInfoPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadBaseVehicleBrandInfoDO> list = stadBaseVehicleBrandInfoService.getStadBaseVehicleBrandInfoPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "平台车辆品牌统计分析月.xls", "数据", StadBaseVehicleBrandInfoRespVO.class,
                        BeanUtils.toBean(list, StadBaseVehicleBrandInfoRespVO.class));
    }

}