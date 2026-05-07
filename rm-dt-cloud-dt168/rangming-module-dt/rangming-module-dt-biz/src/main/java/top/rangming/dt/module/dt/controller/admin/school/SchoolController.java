package top.rangming.dt.module.dt.controller.admin.school;

import top.rangming.dt.module.dt.controller.admin.regions.vo.RegionsPageReqVO;
import top.rangming.dt.module.dt.controller.admin.regions.vo.RegionsRespVO;
import top.rangming.dt.module.dt.controller.admin.student.vo.StudentRespVO;
import top.rangming.dt.module.dt.dal.dataobject.regions.RegionsDO;
import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import top.rangming.dt.module.dt.service.car.CarService;
import top.rangming.dt.module.dt.service.coach.CoachService;
import top.rangming.dt.module.dt.service.regions.RegionsService;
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

import top.rangming.dt.module.dt.controller.admin.school.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
import top.rangming.dt.module.dt.service.school.SchoolService;
import top.rangming.dt.module.dt.service.student.StudentService;

@Tag(name = "管理后台 - 培训机构表，即驾校")
@RestController
@RequestMapping("/dt168/school")
@Validated
public class SchoolController {

    @Resource
    private SchoolService schoolService;
    @Resource
    private CarService carService;
    @Resource
    private RegionsService regionsService;
    @Resource
    private CoachService coachService;
    @Resource
    private StudentService studentService;

//    @PostMapping("/getCounts")
//    @Operation(summary = "根据驾校或地区查询相关统计数据")
//    @PermitAll
//    public CommonResult<Map<String, Long>> getCounts(
//            @RequestBody(required = false) Map<String, List<Long>> params
//    ) {
//        // 处理空参数，确保获取到的是列表而不是null
//        List<Long> region = params != null ? params.getOrDefault("region", new ArrayList<>()) : new ArrayList<>();
//        List<Long> school = params != null ? params.getOrDefault("school", new ArrayList<>()) : new ArrayList<>();
//
//        Map<String, Long> resultMap = new HashMap<>();
//        List<String> inscodeList = new ArrayList<>();
//        boolean isQueryAll = false; // 标记是否需要查询全部数据
//
//        // 处理查询参数逻辑
//        if (!school.isEmpty()) {
//            // 情况一：根据schoolid查询对应的inscode
//            inscodeList = schoolService.getInscodeBySchoolIds(school);
//        } else if (!region.isEmpty()) {
//            // 情况二：根据areaid查询对应的inscode
//            inscodeList = schoolService.getInscodeByAreaIds(region);
//            // 当region不为空但未查询到inscode时，保持inscodeList为空（后续会返回0）
//        } else {
//            // 情况三：两个列表都为空，查询所有数据
//            isQueryAll = true;
//        }
//
//        // 调用各Service的统计方法
//        Long schoolCount;
//        Long carCount;
//        Long regionCount;
//        Long coachCount;
//
//        if (isQueryAll) {
//            // 查询所有数据
//            schoolCount = schoolService.countAllSchools(null);
//            carCount = carService.countAllCars(null);
//            regionCount = regionsService.countAllRegions(null);
//            coachCount = coachService.countAllCoaches(null);
//        } else {
//            // 根据inscode查询，若inscodeList为空则返回0
//            String[] inscodeArray = inscodeList.toArray(new String[0]);
//            schoolCount = inscodeList.isEmpty() ? 0L : schoolService.countAllSchools(inscodeArray);
//            carCount = inscodeList.isEmpty() ? 0L : carService.countAllCars(inscodeArray);
//            regionCount = inscodeList.isEmpty() ? 0L : regionsService.countAllRegions(inscodeArray);
//            coachCount = inscodeList.isEmpty() ? 0L : coachService.countAllCoaches(inscodeArray);
//        }
//
//        // 封装结果到Map
//        resultMap.put("schoolCount", schoolCount);
//        resultMap.put("carCount", carCount);
//        resultMap.put("regionCount", regionCount);
//        resultMap.put("coachCount", coachCount);
//
//        return success(resultMap);
//    }
    @PostMapping("/getCounts")
    @Operation(summary = "根据驾校或地区查询相关统计数据")
    @PermitAll
    public CommonResult<Map<String, Long>> getCounts(
            @RequestBody(required = false) Map<String, List<Long>> params
    ) {
        // 处理空参数，确保获取到的是列表而不是null
        List<Long> region = params != null ? params.getOrDefault("region", new ArrayList<>()) : new ArrayList<>();
        List<Long> school = params != null ? params.getOrDefault("school", new ArrayList<>()) : new ArrayList<>();

        Map<String, Long> resultMap = new HashMap<>();
        List<String> creditcodeList = new ArrayList<>();
        boolean isQueryAll = false; // 标记是否需要查询全部数据

        // 处理查询参数逻辑
        if (!school.isEmpty()) {
            // 情况一：根据schoolid查询对应的creditcode
            creditcodeList = schoolService.getCreditcodesBySchoolIds(school);
        } else if (!region.isEmpty()) {
            // 情况二：根据areaid查询对应的creditcode
            creditcodeList = schoolService.getCreditcodesByAreaIds(region);
            // 当region不为空但未查询到creditcode时，保持creditcodeList为空（后续会返回0）
        } else {
            // 情况三：两个列表都为空，查询所有数据
            isQueryAll = true;
        }

        // 调用各Service的统计方法
        Long schoolCount;
        Long carCount;
        Long regionCount;
        Long coachCount;

        if (isQueryAll) {
            // 查询所有数据
            schoolCount = schoolService.countAllSchools(null);
            carCount = carService.countAllCars(null);
            regionCount = regionsService.countAllRegions(null);
            coachCount = coachService.countAllCoaches(null);
        } else {
            // 根据creditcode查询，若creditcodeList为空则返回0
            String[] creditcodeArray = creditcodeList.toArray(new String[0]);
            schoolCount = creditcodeList.isEmpty() ? 0L : schoolService.countAllSchools(creditcodeArray);
            carCount = creditcodeList.isEmpty() ? 0L : carService.countAllCars(creditcodeArray);
            regionCount = creditcodeList.isEmpty() ? 0L : regionsService.countAllRegions(creditcodeArray);
            coachCount = creditcodeList.isEmpty() ? 0L : coachService.countAllCoaches(creditcodeArray);
        }

        // 封装结果到Map
        resultMap.put("schoolCount", schoolCount);
        resultMap.put("carCount", carCount);
        resultMap.put("regionCount", regionCount);
        resultMap.put("coachCount", coachCount);

        return success(resultMap);
    }


    @GetMapping("/ESCountbySchoolName")
    @Operation(summary = "根据驾校或地区查询相关统计数据")
    @PermitAll
    public CommonResult<Map<String, Long>> ESCountbySchoolName(@RequestParam("schoolName") String schoolName) {

        Map<String, Long> resultMap = new HashMap<>();
        String creditcode = schoolService.getByName(schoolName).getCreditcode();
        //将creditcode分装为只有一个元素的数组
        String[] creditcodeArray = new String[]{creditcode};
        // 调用各Service的统计方法
        Long studentCount;
        Long carCount;
        Long regionCount;
        Long coachCount;

        // 根据creditcode查询
        studentCount = studentService.countAllStudents(creditcodeArray);
        carCount =  carService.countAllCars(creditcodeArray);
        regionCount =  regionsService.countAllRegions(creditcodeArray);
        coachCount = coachService.countAllCoaches(creditcodeArray);

        // 封装结果到Map
        resultMap.put("StudentCount", studentCount);
        resultMap.put("carCount", carCount);
        resultMap.put("regionCount", regionCount);
        resultMap.put("coachCount", coachCount);

        return success(resultMap);
    }



    @PostMapping("/create")
    @Operation(summary = "创建培训机构表，即驾校")
    @PreAuthorize("@ss.hasPermission('dt:school:create')")
    public CommonResult<Integer> createSchool(@Valid @RequestBody SchoolSaveReqVO createReqVO) {
        return success(schoolService.createSchool(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新培训机构表，即驾校")
    @PreAuthorize("@ss.hasPermission('dt:school:update')")
    public CommonResult<Boolean> updateSchool(@Valid @RequestBody SchoolSaveReqVO updateReqVO) {
        schoolService.updateSchool(updateReqVO);
        return success(true);
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除培训机构表，即驾校")
    @Parameter(name = "id", description = "编号", required = true)
    @PreAuthorize("@ss.hasPermission('dt:school:delete')")
    public CommonResult<Boolean> deleteSchool(@RequestParam("id") Integer id) {
        schoolService.deleteSchool(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得培训机构表，即驾校")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('dt:school:query')")
    @PermitAll
    public CommonResult<SchoolRespVO> getSchool(@RequestParam("id") Integer id) {
        SchoolDO school = schoolService.getSchool(id);
        return success(BeanUtils.toBean(school, SchoolRespVO.class));
    }

    @GetMapping("/getJPschoolId")
    @Operation(summary = "获得培训机构表，即驾校")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('dt:school:query')")
    @PermitAll
    public CommonResult<Integer> getJPschoolId(@RequestParam("id") Integer id) {
        Integer Id = schoolService.getJPschoolId(id);
        return success(Id);
    }

    @GetMapping("/page")
    @Operation(summary = "获得培训机构表，即驾校分页")
//    @PreAuthorize("@ss.hasPermission('dt:school:query')")
    @PermitAll
    public CommonResult<PageResult<SchoolRespVO>> getSchoolPage(@Valid SchoolPageReqVO pageReqVO) {
        PageResult<SchoolDO> pageResult = schoolService.getSchoolPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SchoolRespVO.class));
    }

    @GetMapping("/pageJX")
    @Operation(summary = "获得培训机构表，即驾校分页")
//    @PreAuthorize("@ss.hasPermission('dt:school:query')")

    @PermitAll
    public CommonResult<PageResult<SchoolRespVO>> getSchoolPage(@RequestParam("schoolName") String schoolName) {
        //1、根据schoolName查询驾校的creditcode
        String creditcode = schoolService.getByName(schoolName).getCreditcode();

        SchoolPageReqVO pageReqVO = new SchoolPageReqVO();
        pageReqVO.setCreditcode(creditcode);
        PageResult<SchoolDO> pageResult = schoolService.getSchoolPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SchoolRespVO.class));
    }






    @GetMapping("/pageNew")
    @Operation(summary = "获得培训机构表，即驾校分页,计算经纬度")
//    @PreAuthorize("@ss.hasPermission('dt:school:query')")
    @PermitAll
    public CommonResult<PageResult<SchoolRespVO>> getSchoolPageNew(@Valid SchoolPageReqVO pageReqVO) {
        PageResult<SchoolDO> pageResult = schoolService.getSchoolPageNew(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SchoolRespVO.class));
    }


    @GetMapping("/select")
    @Operation(summary = "获得培训机构表，即驾校分页")
//    @PreAuthorize("@ss.hasPermission('dt:school:query')")
    @PermitAll
    public CommonResult<PageResult<SchSelectRespVO>> getSchoolSelect(@Valid SchoolPageReqVO pageReqVO) {
        PageResult<SchoolDO> pageResult = schoolService.getSchoolAll(pageReqVO);
        return success(BeanUtils.toBean(pageResult, SchSelectRespVO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出培训机构表，即驾校 Excel")
    @PreAuthorize("@ss.hasPermission('dt:school:export')")
    @ApiAccessLog(operateType = EXPORT)
    public void exportSchoolExcel(@Valid SchoolPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<SchoolDO> list = schoolService.getSchoolPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "培训机构表，即驾校.xls", "数据", SchoolRespVO.class,
                        BeanUtils.toBean(list, SchoolRespVO.class));
    }

    @PostMapping("/data")
    @Operation(summary = "通过机构id查询学校基本信息")
    @PreAuthorize("@ss.hasPermission('dt:school:query')")
    public CommonResult<List<SchoolRespVO>> getSchoolList(@RequestBody List<String> schoolCodes) {
        List<SchoolDO> result = schoolService.getSchoolList(schoolCodes);
        return success(BeanUtils.toBean(result, SchoolRespVO.class));
    }

    @GetMapping("/student-statistics")
    @Operation(summary = "通过驾校id统计学生数据（性别、年龄、报考车型分布）")
//@PreAuthorize("@ss.hasPermission('dt:school:query')")
    @PermitAll
    @Parameter(name = "schoolId", description = "驾校ID", required = true)
    public CommonResult<StudentStatisticsRespVO> getStudentStatistics(@RequestParam("schoolId") int schoolId) {
        StudentStatisticsRespVO result = schoolService.getStudentStatistics(schoolId);
        return success(result);
    }

    @GetMapping("/rate-statistics")
    @Operation(summary = "统计驾校平均通过率、事故率和违法率")
    @Parameter(name = "schoolId", description = "驾校ID", required = true)
    @PermitAll
    public CommonResult<SchoolRateStatRespVO> statSchoolRates(
            @RequestParam @NotNull(message = "驾校ID不能为空") int schoolId) {
        return CommonResult.success(schoolService.statSchoolRates(schoolId));
    }


}