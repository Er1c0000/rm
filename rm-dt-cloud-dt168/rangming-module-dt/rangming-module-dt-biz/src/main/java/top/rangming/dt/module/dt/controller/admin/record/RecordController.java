package top.rangming.dt.module.dt.controller.admin.record;


import cn.hutool.core.bean.BeanUtil;
import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;
import top.rangming.dt.framework.excel.core.util.ExcelUtils;
import top.rangming.dt.framework.tenant.core.context.TenantContextHolder;
import top.rangming.dt.module.dt.controller.admin.coach.vo.CoachRespVO;
import top.rangming.dt.module.dt.controller.admin.record.vo.*;
import top.rangming.dt.module.dt.controller.admin.student.vo.StudentRespVO;
import top.rangming.dt.module.dt.dal.dataobject.coach.CoachDO;
import top.rangming.dt.module.dt.dal.dataobject.record.TeachRecorddtlDO;
import top.rangming.dt.module.dt.dal.dataobject.record.TeachTimeDO;
import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import top.rangming.dt.module.dt.service.coach.CoachService;
import top.rangming.dt.module.dt.service.record.RecordService;
import top.rangming.dt.module.dt.service.record.RecordTimeService;
import top.rangming.dt.module.dt.service.record.RecordTimeServiceImpl;
import top.rangming.dt.module.dt.service.student.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

@Tag(name = "电子教学日志信息")
@RestController
@RequestMapping("/dt168/classrecord")
@Validated
public class RecordController {
    @Autowired  //按名字注入 用Resource要报错
    private RecordService recordService;

    @Resource
    private StudentService studentService;
    @Resource
    private RecordTimeService recordTimeService;

    @PostMapping("/data")
    @Operation(summary = "获取日志详情") //和studentcontroller的接口差不多，后续可能不同
    public CommonResult<RecordPeriodVO> getBaseInfo(String recnum) { //用返回的学生id查详细信息
        TenantContextHolder.setIgnore(true); //避免多租户问题
        TeachRecorddtlDO teachRecorddtl = recordService.getBaseInfo(recnum);

        return success(BeanUtils.toBean(teachRecorddtl, RecordPeriodVO.class));
    }

    @PostMapping("/list")
    @Operation(summary = "获取每分钟日志详情") //和studentcontroller的接口差不多，后续可能不同
    public CommonResult<List<RecordTimeVO>> getMinuteInfo(String recnum) {
        TenantContextHolder.setIgnore(true); //避免多租户问题
        List<TeachTimeDO> teachTimeList = recordTimeService.getMinuteInfo(recnum);

        List<RecordTimeVO> voList = teachTimeList.stream()
                .map(item -> {
                    RecordTimeVO vo = new RecordTimeVO();
                    BeanUtils.copyProperties(item, vo);
                    return vo;
                }).collect(Collectors.toList());

        return success(voList);

    }
    @PostMapping("/page")
    @Operation(summary = "获取电子日志列表")
    //@PreAuthorize("@ss.hasPermission('product:spu:query')")
    public CommonResult<PageResult<RecordPageResVO>> getRecordPage(@Valid @RequestBody  RecordPageReqVO pageVO) {
        TenantContextHolder.setIgnore(true); //避免多租户问题


        PageResult<RecordPageResVO> pageResult = recordService.getRecPage(pageVO);
        return success(BeanUtils.toBean(pageResult, RecordPageResVO.class));
    }
    @GetMapping("/export-excel")
    @Operation(summary = "导出学员电子教学日志详情 Excel")
    @PreAuthorize("@ss.hasPermission('dt:teach-recorddtl:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportTeachRecorddtlExcel(@Valid  @RequestBody RecordPageReqVO pageReqVO,
                                          HttpServletResponse response) throws IOException {
        TenantContextHolder.setIgnore(true); //避免多租户问题
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<RecordPageResVO> list = recordService.getRecPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "学员电子教学日志详情.xls", "数据", RecordPageResVO.class,
                BeanUtils.toBean(list, RecordPageResVO.class));
    }
}
