package top.rangming.dt.dt174.controller.admin.teachsubject;

import top.rangming.dt.framework.tenant.core.context.TenantContextHolder;
import top.rangming.dt.dt174.controller.admin.teachsubject.vo.TeachSubjectPageReqVO;
import top.rangming.dt.dt174.controller.admin.teachsubject.vo.TeachSubjectRespVO;
import top.rangming.dt.dt174.controller.admin.teachsubject.vo.TeachSubjectSaveReqVO;
import top.rangming.dt.dt174.service.teachsubject.TeachSubjectService;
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

import top.rangming.dt.dt174.dal.dataobject.teachsubject.TeachSubjectDO;

@Tag(name = "管理后台 - 学员阶段培训")
@RestController
@RequestMapping("/dt/teach-subject")
@Validated
public class TeachSubjectController {

    @Resource
    private TeachSubjectService teachSubjectService;

    @PostMapping("/create")
    @Operation(summary = "创建学员阶段培训")
    @PreAuthorize("@ss.hasPermission('dt:teach-subject:create')")
    public CommonResult<Integer> createTeachSubject(@Valid @RequestBody TeachSubjectSaveReqVO createReqVO) {
        return success(teachSubjectService.createTeachSubject(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新学员阶段培训")
    @PreAuthorize("@ss.hasPermission('dt:teach-subject:update')")
    public CommonResult<Boolean> updateTeachSubject(@Valid @RequestBody TeachSubjectSaveReqVO updateReqVO) {
        teachSubjectService.updateTeachSubject(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除学员阶段培训")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:teach-subject:delete')")
    public CommonResult<Boolean> deleteTeachSubject(@RequestParam("id") Integer id) {
        teachSubjectService.deleteTeachSubject(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得学员阶段培训")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
    @PreAuthorize("@ss.hasPermission('dt:teach-subject:query')")
    public CommonResult<TeachSubjectRespVO> getTeachSubject(@RequestParam("id") Integer id) {
        TeachSubjectDO teachSubject = teachSubjectService.getTeachSubject(id);
        return success(BeanUtils.toBean(teachSubject, TeachSubjectRespVO.class));
    }

    @PostMapping("/page")
    @Operation(summary = "获得学员阶段培训分页")
//    @PreAuthorize("@ss.hasPermission('dt:teach-subject:query')")
    @PermitAll
    public CommonResult<PageResult<TeachSubjectRespVO>> getTeachSubjectPage(@Valid @RequestBody TeachSubjectPageReqVO pageReqVO) {
        TenantContextHolder.setIgnore(true); //避免多租户问题
        System.out.println("pageReqVO"+pageReqVO);
        PageResult<TeachSubjectDO> pageResult = teachSubjectService.getTeachSubjectPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, TeachSubjectRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出学员阶段培训 Excel")
    @PreAuthorize("@ss.hasPermission('dt:teach-subject:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportTeachSubjectExcel(@Valid TeachSubjectPageReqVO pageReqVO,
                                        HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<TeachSubjectDO> list = teachSubjectService.getTeachSubjectPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "学员阶段培训.xls", "数据", TeachSubjectRespVO.class,
                BeanUtils.toBean(list, TeachSubjectRespVO.class));
    }

}