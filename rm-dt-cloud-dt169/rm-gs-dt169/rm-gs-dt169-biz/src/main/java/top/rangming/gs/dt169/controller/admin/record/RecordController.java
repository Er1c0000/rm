package top.rangming.gs.dt169.controller.admin.record;


import top.rangming.gs.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.gs.framework.common.pojo.CommonResult;
import top.rangming.gs.framework.common.pojo.PageParam;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.util.object.BeanUtils;
import top.rangming.gs.framework.excel.core.util.ExcelUtils;
import top.rangming.gs.framework.tenant.core.context.TenantContextHolder;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageReqVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPageResVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordPeriodVO;
import top.rangming.gs.dt169.controller.admin.record.vo.RecordTimeVO;
import top.rangming.gs.dt169.dal.dataobject.record.TeachRecorddtlDO;
import top.rangming.gs.dt169.dal.dataobject.record.TeachTimeDO;
import top.rangming.gs.dt169.service.record.RecordService;
import top.rangming.gs.dt169.service.record.RecordTimeService;
import top.rangming.gs.dt169.service.student.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import static top.rangming.gs.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.gs.framework.common.pojo.CommonResult.success;

@Tag(name = "电子教学日志信息")
@RestController
@RequestMapping("/dt169/classrecord")
@Validated
public class RecordController {
    @Autowired  //按名字注入 用Resource要报错
    private RecordService recordService;

    @Resource
    private StudentService studentService;
    @Resource
    private RecordTimeService recordTimeService;

    @PostMapping("/page")
    @Operation(summary = "获取电子日志列表")
//@PreAuthorize("@ss.hasPermission('product:spu:query')")
    @PermitAll
    public CommonResult<PageResult<RecordPageResVO>> getRecordPage(@Valid @RequestBody RecordPageReqVO pageVO) {
        TenantContextHolder.setIgnore(true); //避免多租户问题

        PageResult<RecordPageResVO> pageResult = recordService.getPage(pageVO);
        return success(pageResult);
    }
    @GetMapping("/export-excel")
    @Operation(summary = "导出学员电子教学日志详情 Excel")
    @PreAuthorize("@ss.hasPermission('dt:teach-recorddtl:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportTeachRecorddtlExcel(@Valid  @RequestBody RecordPageReqVO pageReqVO,
                                          HttpServletResponse response) throws IOException {
        TenantContextHolder.setIgnore(true); //避免多租户问题
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RecordPageResVO> list = recordService.getPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "学员电子教学日志详情.xls", "数据", RecordPageResVO.class,
                BeanUtils.toBean(list, RecordPageResVO.class));
    }
}
