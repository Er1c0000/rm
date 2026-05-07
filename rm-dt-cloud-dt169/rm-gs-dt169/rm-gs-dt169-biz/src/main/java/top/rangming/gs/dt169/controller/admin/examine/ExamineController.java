package top.rangming.gs.dt169.controller.admin.examine;

import org.springframework.web.bind.annotation.*;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.security.access.prepost.PreAuthorize;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.Operation;

import javax.validation.*;
import javax.servlet.http.*;
import java.util.*;
import java.io.IOException;

import top.rangming.gs.framework.common.pojo.PageParam;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.pojo.CommonResult;
import top.rangming.gs.framework.common.util.object.BeanUtils;

import static top.rangming.gs.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.gs.framework.common.pojo.CommonResult.success;

import top.rangming.gs.framework.excel.core.util.ExcelUtils;

import top.rangming.gs.framework.apilog.core.annotation.ApiAccessLog;

import top.rangming.gs.dt169.controller.admin.examine.vo.ExaminePageReqVO;
import top.rangming.gs.dt169.controller.admin.examine.vo.ExamineRespVO;
import top.rangming.gs.dt169.controller.admin.examine.vo.ExamineSaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.examine.ExamineDO;
import top.rangming.gs.dt169.service.examine.ExamineService;

@Tag(name = "管理后台 - 考核员信息")
@RestController
@RequestMapping("/dt169/examine")
@Validated
public class ExamineController {

    @Resource
    private ExamineService examineService;

    @PostMapping("/create")
    @Operation(summary = "创建考核员信息")
    @PreAuthorize("@ss.hasPermission('dt:examine:create')")
    public CommonResult<Integer> createExamine(@Valid @RequestBody ExamineSaveReqVO createReqVO) {
        return success(examineService.createExamine(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新考核员信息")
    @PreAuthorize("@ss.hasPermission('dt:examine:update')")
    public CommonResult<Boolean> updateExamine(@Valid @RequestBody ExamineSaveReqVO updateReqVO) {
        examineService.updateExamine(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除考核员信息")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:examine:delete')")
    public CommonResult<Boolean> deleteExamine(@RequestParam("id") Integer id) {
        examineService.deleteExamine(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得考核员信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('dt:examine:query')")
    public CommonResult<ExamineRespVO> getExamine(@RequestParam("id") Integer id) {
        ExamineDO examine = examineService.getExamine(id);
        return success(BeanUtils.toBean(examine, ExamineRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得考核员信息分页")
    @PreAuthorize("@ss.hasPermission('dt:examine:query')")
    public CommonResult<PageResult<ExamineRespVO>> getExaminePage(@Valid ExaminePageReqVO pageReqVO) {
        PageResult<ExamineDO> pageResult = examineService.getExaminePage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, ExamineRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出考核员信息 Excel")
    @PreAuthorize("@ss.hasPermission('dt:examine:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportExamineExcel(@Valid ExaminePageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<ExamineDO> list = examineService.getExaminePage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "考核员信息.xls", "数据", ExamineRespVO.class,
                        BeanUtils.toBean(list, ExamineRespVO.class));
    }

}