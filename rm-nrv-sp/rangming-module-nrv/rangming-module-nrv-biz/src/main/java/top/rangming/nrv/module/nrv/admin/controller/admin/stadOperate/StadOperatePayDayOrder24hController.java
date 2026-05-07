package top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadOperate.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOperate.StadOperatePayDayOrder24hDO;
import top.rangming.nrv.module.nrv.admin.service.stadOperate.StadOperatePayDayOrder24hService;

@Tag(name = "管理后台 - 24小时订单")
@RestController
@RequestMapping("/nrv/stad-operate-pay-day-order24h")
@Validated
public class StadOperatePayDayOrder24hController {

    @Resource
    private StadOperatePayDayOrder24hService stadOperatePayDayOrder24hService;

    @PostMapping("/create")
    @Operation(summary = "创建24小时订单")
    @PreAuthorize("@ss.hasPermission('nrv:stad-operate-pay-day-order24h:create')")
    public CommonResult<Integer> createStadOperatePayDayOrder24h(@Valid @RequestBody StadOperatePayDayOrder24hSaveReqVO createReqVO) {
        return success(stadOperatePayDayOrder24hService.createStadOperatePayDayOrder24h(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新24小时订单")
    @PreAuthorize("@ss.hasPermission('nrv:stad-operate-pay-day-order24h:update')")
    public CommonResult<Boolean> updateStadOperatePayDayOrder24h(@Valid @RequestBody StadOperatePayDayOrder24hSaveReqVO updateReqVO) {
        stadOperatePayDayOrder24hService.updateStadOperatePayDayOrder24h(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除24小时订单")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-operate-pay-day-order24h:delete')")
    public CommonResult<Boolean> deleteStadOperatePayDayOrder24h(@RequestParam("id") Integer id) {
        stadOperatePayDayOrder24hService.deleteStadOperatePayDayOrder24h(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得24小时订单")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-operate-pay-day-order24h:query')")
    @PermitAll
    public CommonResult<StadOperatePayDayOrder24hRespVO> getStadOperatePayDayOrder24h(@RequestParam("id") Integer id) {
        StadOperatePayDayOrder24hDO stadOperatePayDayOrder24h = stadOperatePayDayOrder24hService.getStadOperatePayDayOrder24h(id);
        return success(BeanUtils.toBean(stadOperatePayDayOrder24h, StadOperatePayDayOrder24hRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得24小时订单分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-operate-pay-day-order24h:query')")
    @PermitAll
    public CommonResult<PageResult<StadOperatePayDayOrder24hRespVO>> getStadOperatePayDayOrder24hPage(@Valid StadOperatePayDayOrder24hPageReqVO pageReqVO) {
        PageResult<StadOperatePayDayOrder24hDO> pageResult = stadOperatePayDayOrder24hService.getStadOperatePayDayOrder24hPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadOperatePayDayOrder24hRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出24小时订单 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-operate-pay-day-order24h:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadOperatePayDayOrder24hExcel(@Valid StadOperatePayDayOrder24hPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadOperatePayDayOrder24hDO> list = stadOperatePayDayOrder24hService.getStadOperatePayDayOrder24hPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "24小时订单.xls", "数据", StadOperatePayDayOrder24hRespVO.class,
                        BeanUtils.toBean(list, StadOperatePayDayOrder24hRespVO.class));
    }

}