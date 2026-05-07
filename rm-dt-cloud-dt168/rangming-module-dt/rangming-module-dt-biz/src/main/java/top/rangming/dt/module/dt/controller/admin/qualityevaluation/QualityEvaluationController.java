package top.rangming.dt.module.dt.controller.admin.qualityevaluation;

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

import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

import top.rangming.dt.framework.excel.core.util.ExcelUtils;

import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;
import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.*;

import top.rangming.dt.module.dt.controller.admin.qualityevaluation.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.qualityevaluation.QualityEvaluationDO;
import top.rangming.dt.module.dt.service.qualityevaluation.QualityEvaluationService;

@Tag(name = "管理后台 - 质量信誉考核")
@RestController
@RequestMapping("/dt168/quality-evaluation")
@Validated
public class QualityEvaluationController {

    @Resource
    private QualityEvaluationService qualityEvaluationService;

    @PostMapping("/create")
    @Operation(summary = "创建质量信誉考核")
    @PreAuthorize("@ss.hasPermission('dt:quality-evaluation:create')")
    public CommonResult<Integer> createQualityEvaluation(@Valid @RequestBody QualityEvaluationSaveReqVO createReqVO) {
        return success(qualityEvaluationService.createQualityEvaluation(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新质量信誉考核")
    @PreAuthorize("@ss.hasPermission('dt:quality-evaluation:update')")
    public CommonResult<Boolean> updateQualityEvaluation(@Valid @RequestBody QualityEvaluationSaveReqVO updateReqVO) {
        qualityEvaluationService.updateQualityEvaluation(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除质量信誉考核")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:quality-evaluation:delete')")
    public CommonResult<Boolean> deleteQualityEvaluation(@RequestParam("id") Integer id) {
        qualityEvaluationService.deleteQualityEvaluation(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得质量信誉考核")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('dt:quality-evaluation:query')")
    public CommonResult<QualityEvaluationRespVO> getQualityEvaluation(@RequestParam("id") Integer id) {
        QualityEvaluationDO qualityEvaluation = qualityEvaluationService.getQualityEvaluation(id);
        return success(BeanUtils.toBean(qualityEvaluation, QualityEvaluationRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得质量信誉考核分页")
//    @PreAuthorize("@ss.hasPermission('dt:quality-evaluation:query')")
    @PermitAll
    public CommonResult<PageResult<QualityEvaluationRespVO>> getQualityEvaluationPage(@Valid QualityEvaluationPageReqVO pageReqVO) {
        PageResult<QualityEvaluationDO> pageResult = qualityEvaluationService.getQualityEvaluationPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, QualityEvaluationRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出质量信誉考核 Excel")
    @PreAuthorize("@ss.hasPermission('dt:quality-evaluation:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportQualityEvaluationExcel(@Valid QualityEvaluationPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<QualityEvaluationDO> list = qualityEvaluationService.getQualityEvaluationPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "质量信誉考核.xls", "数据", QualityEvaluationRespVO.class,
                        BeanUtils.toBean(list, QualityEvaluationRespVO.class));
    }

    // 新增接口：查询通过率数据
    @PostMapping("/pass-rate")
    @Operation(summary = "查询驾校各科目月度通过率")
    @PermitAll
    public CommonResult<PassRateRespVO> getPassRate(@Validated @RequestBody PassRateReqVO reqVO) {
        return CommonResult.success(qualityEvaluationService.getPassRateBySchoolAndMonths(reqVO));
    }

}