package top.rangming.nrv.module.nrv.admin.controller.admin.progress;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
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

import top.rangming.nrv.module.nrv.admin.controller.admin.progress.vo.*;
import top.rangming.nrv.module.nrv.admin.dal.dataobject.progress.ProgressDO;
import top.rangming.nrv.module.nrv.admin.service.progress.ProgressService;

@Tag(name = "管理后台 - 订单过程")
@RestController
@RequestMapping("/nrv/progress")
@Validated
public class ProgressController {

    @Resource
    private ProgressService progressService;

    @PostMapping("/create")
    @Operation(summary = "创建订单过程")
//    @PreAuthorize("@ss.hasPermission('nrv:progress:create')")
    @PermitAll
    public CommonResult<String> createProgress(@Valid @RequestBody ProgressSaveReqVO createReqVO) {
        return success(progressService.createProgress(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新订单过程")
//    @PreAuthorize("@ss.hasPermission('nrv:progress:update')")
    @PermitAll
    public CommonResult<Boolean> updateProgress(@Valid @RequestBody ProgressSaveReqVO updateReqVO) {
        progressService.updateProgress(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除订单过程")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('nrv:progress:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteProgress(@RequestParam("id") String id) {
        progressService.deleteProgress(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得订单过程")
    @Parameter(name = "orderId", description = "订单编号", required = true, example = "BZ250916104951705009204")
//    @PreAuthorize("@ss.hasPermission('nrv:progress:query')")
    @PermitAll
    public CommonResult<Map<String, Object>> getProgress(@RequestParam("orderId") String orderId) {
        Map<String, Object> progress = progressService.getProgress(orderId);
        return success(progress);
    }

    @GetMapping("/page")
    @Operation(summary = "获得订单过程分页")
//    @PreAuthorize("@ss.hasPermission('nrv:progress:query')")
    @PermitAll
    public CommonResult<PageResult<ProgressRespVO>> getProgressPage(@Valid ProgressPageReqVO pageReqVO) {
        PageResult<ProgressDO> pageResult = progressService.getProgressPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ProgressRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出订单过程 Excel")
//    @PreAuthorize("@ss.hasPermission('nrv:progress:export')")
    @ApiAccessLog(operateType = EXPORT)
    @PermitAll
    public void exportProgressExcel(@Valid ProgressPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ProgressDO> list = progressService.getProgressPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "订单过程.xls", "数据", ProgressRespVO.class,
                        BeanUtils.toBean(list, ProgressRespVO.class));
    }

}