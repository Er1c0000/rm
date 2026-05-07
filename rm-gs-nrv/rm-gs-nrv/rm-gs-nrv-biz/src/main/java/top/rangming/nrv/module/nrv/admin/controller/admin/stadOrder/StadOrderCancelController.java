package top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder;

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

import top.rangming.nrv.module.nrv.admin.controller.admin.stadOrder.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderCancelDO;
import top.rangming.nrv.module.nrv.admin.service.stadOrder.StadOrderCancelService;

@Tag(name = "管理后台 - 删除订单统计")
@RestController
@RequestMapping("/nrv/stad-order-cancel")
@Validated
public class StadOrderCancelController {

    @Resource
    private StadOrderCancelService stadOrderCancelService;

    @PostMapping("/create")
    @Operation(summary = "创建删除订单统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-cancel:create')")
    public CommonResult<Long> createStadOrderCancel(@Valid @RequestBody StadOrderCancelSaveReqVO createReqVO) {
        return success(stadOrderCancelService.createStadOrderCancel(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新删除订单统计")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-cancel:update')")
    public CommonResult<Boolean> updateStadOrderCancel(@Valid @RequestBody StadOrderCancelSaveReqVO updateReqVO) {
        stadOrderCancelService.updateStadOrderCancel(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除删除订单统计")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-cancel:delete')")
    public CommonResult<Boolean> deleteStadOrderCancel(@RequestParam("id") Long id) {
        stadOrderCancelService.deleteStadOrderCancel(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得删除订单统计")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-order-cancel:query')")
    @PermitAll
    public CommonResult<StadOrderCancelRespVO> getStadOrderCancel(@RequestParam("id") Long id) {
        StadOrderCancelDO stadOrderCancel = stadOrderCancelService.getStadOrderCancel(id);
        return success(BeanUtils.toBean(stadOrderCancel, StadOrderCancelRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得删除订单统计分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-order-cancel:query')")
    @PermitAll
    public CommonResult<PageResult<StadOrderCancelRespVO>> getStadOrderCancelPage(@Valid StadOrderCancelPageReqVO pageReqVO) {
        PageResult<StadOrderCancelDO> pageResult = stadOrderCancelService.getStadOrderCancelPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadOrderCancelRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出删除订单统计 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-cancel:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadOrderCancelExcel(@Valid StadOrderCancelPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadOrderCancelDO> list = stadOrderCancelService.getStadOrderCancelPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "删除订单统计.xls", "数据", StadOrderCancelRespVO.class,
                        BeanUtils.toBean(list, StadOrderCancelRespVO.class));
    }

}