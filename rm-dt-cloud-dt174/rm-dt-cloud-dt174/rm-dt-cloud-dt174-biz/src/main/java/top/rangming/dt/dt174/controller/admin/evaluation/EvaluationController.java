package top.rangming.dt.dt174.controller.admin.evaluation;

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

import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

import top.rangming.dt.framework.excel.core.util.ExcelUtils;

import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;

import top.rangming.dt.dt174.controller.admin.evaluation.vo.EvaluationPageReqVO;
import top.rangming.dt.dt174.controller.admin.evaluation.vo.EvaluationRespVO;
import top.rangming.dt.dt174.controller.admin.evaluation.vo.EvaluationSaveReqVO;
import top.rangming.dt.dt174.dal.dataobject.evaluation.EvaluationDO;
import top.rangming.dt.dt174.service.evaluation.EvaluationService;

@Tag(name = "管理后台 - 评价信息")
@RestController
@RequestMapping("/dt/evaluation")
@Validated
public class EvaluationController {

    @Resource
    private EvaluationService evaluationService;

    @PostMapping("/create")
    @Operation(summary = "创建评价信息")
    @PreAuthorize("@ss.hasPermission('dt:evaluation:create')")
    public CommonResult<Long> createEvaluation(@Valid @RequestBody EvaluationSaveReqVO createReqVO) {
        return success(evaluationService.createEvaluation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新评价信息")
    @PreAuthorize("@ss.hasPermission('dt:evaluation:update')")
    public CommonResult<Boolean> updateEvaluation(@Valid @RequestBody EvaluationSaveReqVO updateReqVO) {
        evaluationService.updateEvaluation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除评价信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:evaluation:delete')")
    public CommonResult<Boolean> deleteEvaluation(@RequestParam("id") Long id) {
        evaluationService.deleteEvaluation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得评价信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('dt:evaluation:query')")
    public CommonResult<EvaluationRespVO> getEvaluation(@RequestParam("id") Long id) {
        EvaluationDO evaluation = evaluationService.getEvaluation(id);
        return success(BeanUtils.toBean(evaluation, EvaluationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得评价信息分页")
//    @PreAuthorize("@ss.hasPermission('dt:evaluation:query')")
    @PermitAll
    public CommonResult<PageResult<EvaluationRespVO>> getEvaluationPage(@Valid EvaluationPageReqVO pageReqVO) {
        PageResult<EvaluationDO> pageResult = evaluationService.getEvaluationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, EvaluationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出评价信息 Excel")
    @PreAuthorize("@ss.hasPermission('dt:evaluation:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportEvaluationExcel(@Valid EvaluationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<EvaluationDO> list = evaluationService.getEvaluationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "评价信息.xls", "数据", EvaluationRespVO.class,
                        BeanUtils.toBean(list, EvaluationRespVO.class));
    }

}