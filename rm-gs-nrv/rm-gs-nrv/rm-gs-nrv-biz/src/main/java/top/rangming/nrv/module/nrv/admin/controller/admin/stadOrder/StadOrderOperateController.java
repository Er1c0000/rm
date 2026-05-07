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
import top.rangming.nrv.module.nrv.admin.dal.dataobject.stadOrder.StadOrderOperateDO;
import top.rangming.nrv.module.nrv.admin.service.stadOrder.StadOrderOperateService;

@Tag(name = "管理后台 - 营运订单数据统计分析")
@RestController
@RequestMapping("/nrv/stad-order-operate")
@Validated
public class StadOrderOperateController {

    @Resource
    private StadOrderOperateService stadOrderOperateService;

    @PostMapping("/create")
    @Operation(summary = "创建营运订单数据统计分析")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-operate:create')")
    public CommonResult<Integer> createStadOrderOperate(@Valid @RequestBody StadOrderOperateSaveReqVO createReqVO) {
        return success(stadOrderOperateService.createStadOrderOperate(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新营运订单数据统计分析")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-operate:update')")
    public CommonResult<Boolean> updateStadOrderOperate(@Valid @RequestBody StadOrderOperateSaveReqVO updateReqVO) {
        stadOrderOperateService.updateStadOrderOperate(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除营运订单数据统计分析")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-operate:delete')")
    public CommonResult<Boolean> deleteStadOrderOperate(@RequestParam("id") Integer id) {
        stadOrderOperateService.deleteStadOrderOperate(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得营运订单数据统计分析")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-order-operate:query')")
    @PermitAll
    public CommonResult<StadOrderOperateRespVO> getStadOrderOperate(@RequestParam("id") Integer id) {
        StadOrderOperateDO stadOrderOperate = stadOrderOperateService.getStadOrderOperate(id);
        return success(BeanUtils.toBean(stadOrderOperate, StadOrderOperateRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得营运订单数据统计分析分页")
//    @PreAuthorize("@ss.hasPermission('nrv:stad-order-operate:query')")
    @PermitAll
    public CommonResult<PageResult<StadOrderOperateRespVO>> getStadOrderOperatePage(@Valid StadOrderOperatePageReqVO pageReqVO) {
        PageResult<StadOrderOperateDO> pageResult = stadOrderOperateService.getStadOrderOperatePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StadOrderOperateRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出营运订单数据统计分析 Excel")
    @PreAuthorize("@ss.hasPermission('nrv:stad-order-operate:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportStadOrderOperateExcel(@Valid StadOrderOperatePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StadOrderOperateDO> list = stadOrderOperateService.getStadOrderOperatePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "营运订单数据统计分析.xls", "数据", StadOrderOperateRespVO.class,
                        BeanUtils.toBean(list, StadOrderOperateRespVO.class));
    }

}