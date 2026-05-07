package top.rangming.dt.module.dt.controller.admin.coach;

import top.rangming.dt.module.dt.controller.admin.school.vo.SchoolRespVO;
import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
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

import top.rangming.dt.module.dt.controller.admin.coach.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.coach.CoachDO;
import top.rangming.dt.module.dt.service.coach.CoachService;
import top.rangming.dt.module.dt.service.school.SchoolService;

@Tag(name = "管理后台 - 教练信息")
@RestController
@RequestMapping("/dt168/coach")
@Validated
public class CoachController {

    @Resource
    private CoachService coachService;

    @Resource
    private SchoolService schoolService;

    @PostMapping("/create")
    @Operation(summary = "创建教练信息")
    @PreAuthorize("@ss.hasPermission('dt:coach:create')")
    public CommonResult<Integer> createCoach(@Valid @RequestBody CoachSaveReqVO createReqVO) {
        String schoolName = createReqVO.getSchoolName();
        SchoolDO school = schoolService.getByName(schoolName);
        String creditcode = school.getCreditcode();
        //将creditcode封装到reqVO中去

        createReqVO.setCreditcode(creditcode);
        return success(coachService.createCoach(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新教练信息")
    @PreAuthorize("@ss.hasPermission('dt:coach:update')")
    public CommonResult<Boolean> updateCoach(@Valid @RequestBody CoachSaveReqVO updateReqVO) {
        coachService.updateCoach(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除教练信息")
    @Parameter(name = "ids", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('dt:coach:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteCoach(@RequestParam("ids") List<Integer> ids) {
        coachService.deleteCoach(ids);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得教练信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('dt:coach:query')")
    @PermitAll
    public CommonResult<CoachRespVO> getCoach(@RequestParam("id") Integer id) {
        CoachDO coach = coachService.getCoach(id);
        return success(BeanUtils.toBean(coach, CoachRespVO.class));
    }

   @GetMapping("/page")
    @PermitAll
    @Operation(summary = "获得教练信息分页")
//    @PreAuthorize("@ss.hasPermission('dt:coach:query')")
    public CommonResult<PageResult<CoachRespVO>> getCoachPage(@Valid CoachPageReqVO pageReqVO) {
        PageResult<CoachDO> pageResult = coachService.getCoachPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CoachRespVO.class));
    }

    @GetMapping("/pageJX")
    @PermitAll
    @Operation(summary = "获得教练信息分页")
//    @PreAuthorize("@ss.hasPermission('dt:coach:query')")
    public CommonResult<PageResult<CoachRespVO>> getCoachPage(@RequestParam("schoolName") String schoolName) {
        //1、根据schoolName查询驾校的creditcode
        String creditcode = schoolService.getByName(schoolName).getCreditcode();
        //2、根据creditcode查询对应的教练员列表
        CoachPageReqVO pageReqVO = new CoachPageReqVO();
        pageReqVO.setCreditcode(creditcode);
        PageResult<CoachDO> pageResult = coachService.getCoachPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, CoachRespVO.class));
    }


    @GetMapping("/export-excel")
    @Operation(summary = "导出教练信息 Excel")
    @PreAuthorize("@ss.hasPermission('dt:coach:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportCoachExcel(@Valid CoachPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<CoachDO> list = coachService.getCoachPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "教练信息.xls", "数据", CoachRespVO.class,
                        BeanUtils.toBean(list, CoachRespVO.class));
    }
    @PostMapping("/data")
    @Operation(summary = "通过教练id查询教练基本信息")
    @PreAuthorize("@ss.hasPermission('dt:coach:query')")
    public CommonResult<List<CoachRespVO>> getSchoolList(@RequestBody List<String> coachCodes) {
        List<CoachDO> result = coachService.getCoachList(coachCodes);
        return success(BeanUtils.toBean(result, CoachRespVO.class));
    }
}