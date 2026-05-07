package top.rangming.dt.dt174.controller.admin.student;

import com.alibaba.fastjson.JSONObject;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import top.rangming.dt.framework.apilog.core.annotation.ApiAccessLog;
import top.rangming.dt.framework.common.pojo.CommonResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;
import top.rangming.dt.framework.excel.core.util.ExcelUtils;
import top.rangming.dt.dt174.controller.admin.student.vo.*;
import top.rangming.dt.dt174.dal.dataobject.school.SchoolDO;
import top.rangming.dt.dt174.dal.dataobject.student.StudentDO;
import top.rangming.dt.dt174.service.school.SchoolService;
import top.rangming.dt.dt174.service.student.StudentService;
import top.rangming.dt.dt174.util.SM4Utils;

import javax.annotation.Resource;
import javax.annotation.security.PermitAll;
import javax.servlet.http.HttpServletResponse;
import javax.validation.Valid;
import java.io.IOException;
import java.util.List;

import static top.rangming.dt.framework.apilog.core.enums.OperateTypeEnum.EXPORT;
import static top.rangming.dt.framework.common.pojo.CommonResult.success;

@Tag(name = "管理后台 - 学员基本信息")
@RestController
@RequestMapping("/dt169/student")
@Validated
@Slf4j
public class StudentController {

    @Resource
    private StudentService studentService;

    @Resource
    private SchoolService schoolService;

    @PostMapping("/create")
    @Operation(summary = "创建学员基本信息")
//    @PreAuthorize("@ss.hasPermission('dt:student:create')")
    @PermitAll
    public CommonResult<Integer> createStudent(@Valid @RequestBody StudentSaveReqVO createReqVO) {
        return success(studentService.createStudent(createReqVO));
    }

    @PutMapping("/update")
    @Operation(summary = "更新学员基本信息")
//    @PreAuthorize("@ss.hasPermission('dt:student:update')")
    @PermitAll
    public CommonResult<Boolean> updateStudent(@Valid @RequestBody StudentSaveReqVO updateReqVO) {
        studentService.updateStudent(updateReqVO);
        return success(true);
    }

    @PostMapping("/saveOrUpdate")
    @Operation(summary = "根据enrollId创建或更新学员信息，统一返回记录ID")
//    @PreAuthorize("@ss.hasPermission('dt:student:update')")
    @PermitAll
    public CommonResult<Integer> saveOrUpdateStudent(@Valid @RequestBody StudentSaveReqVO reqVO) {
//        // 检查是否提供了enrollId
//        if (reqVO.getEnrollId() == null) {
//            return CommonResult.error("enrollId不能为空");
//        }

        //打印reqVO
        log.info("reqVO:{}", reqVO);
        String schoolName = reqVO.getSchoolName();
        SchoolDO school = schoolService.getByName(schoolName);
        String creditcode = school.getCreditcode();
        //将creditcode封装到reqVO中去

        reqVO.setCreditcode(creditcode);
        log.info("已为学员设置学校信用代码：{}", school.getCreditcode());

        // 调用服务层的方法查询记录
        StudentDO existing = studentService.getByEnrollId(reqVO.getEnrollId());
        if (existing != null) {
            log.info("已经有对应的报名信息，更新对应的报名信息表！");
            // 如果存在，更新记录并返回原有ID
            reqVO.setId(existing.getId());
            studentService.updateStudent(reqVO);
            return success(existing.getId());
        } else {
            log.info("没有对应的报名信息，创建新的报名信息表！");
            // 如果不存在，创建新记录并返回新ID
            Integer newId = studentService.createStudent(reqVO);
            return success(newId);
        }
    }

    @DeleteMapping("/delete")
    @Operation(summary = "删除学员基本信息")
    @Parameter(name = "id", description = "编号", required = true)
//    @PreAuthorize("@ss.hasPermission('dt:student:delete')")
    @PermitAll
    public CommonResult<Boolean> deleteStudent(@RequestParam("id") Integer id) {
        studentService.deleteStudent(id);
        return success(true);
    }

    @GetMapping("/get")
    @Operation(summary = "获得学员基本信息")
    @Parameter(name = "id", description = "编号", required = true, example = "1024")
//    @PreAuthorize("@ss.hasPermission('dt:student:query')")
    @PermitAll
    public CommonResult<StudentRespVO> getStudent(@RequestParam("id") Integer id) {
        StudentDO student = studentService.getStudent(id);
        return success(BeanUtils.toBean(student, StudentRespVO.class));
    }

    @GetMapping("/page")
    @Operation(summary = "获得学员基本信息分页")
//    @PreAuthorize("@ss.hasPermission('dt:student:query')")
    @PermitAll
    public CommonResult<PageResult<StudentRespVO>> getStudentPage(@Valid StudentPageReqVO pageReqVO) {
        PageResult<StudentRespVO> pageResult = studentService.getStudentPageNew(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StudentRespVO.class));
    }

    @GetMapping("/pageJX")
    @Operation(summary = "获得学员基本信息分页")
//    @PreAuthorize("@ss.hasPermission('dt:student:query')")

    @PermitAll
    public CommonResult<PageResult<StudentRespVO>> getStudentPagejx(@RequestParam("schoolName") String schoolName) {
        //1、根据schoolName查询驾校的creditcode
        String creditcode = schoolService.getByName(schoolName).getCreditcode();
        log.info("controller层的creditcode:"+creditcode);
        StudentPageReqVO pageReqVO = new StudentPageReqVO();
        pageReqVO.setCreditcode(creditcode);
        //打印pageReqVO
        log.info("pageReqVO:{}", pageReqVO);
        PageResult<StudentRespVO> pageResult = studentService.getStudentPageNew(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StudentRespVO.class));
    }



    @GetMapping("/select")
    @Operation(summary = "获得学员基本信息分页")
//    @PreAuthorize("@ss.hasPermission('dt:student:query')")
    @PermitAll
    public CommonResult<PageResult<StudentDO>> getStudentPageNew(@Valid StudentPageReqVO pageReqVO) {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);//page返回所有数据
        PageResult<StudentDO> pageResult = studentService.getStudentPage(pageReqVO);
        return success(BeanUtils.toBean(pageResult, StudentDO.class));
    }

    @GetMapping("/export-excel")
    @Operation(summary = "导出学员基本信息 Excel")
//    @PreAuthorize("@ss.hasPermission('dt:student:export')")
    @ApiAccessLog(operateType = EXPORT)
    @PermitAll
    public void exportStudentExcel(@Valid StudentPageReqVO pageReqVO,
              HttpServletResponse response) throws IOException {
        pageReqVO.setPageSize(PageParam.PAGE_SIZE_NONE);
        List<StudentDO> list = studentService.getStudentPage(pageReqVO).getList();
        // 导出 Excel
        ExcelUtils.write(response, "学员基本信息.xls", "数据", StudentRespVO.class,
                        BeanUtils.toBean(list, StudentRespVO.class));
    }
    @PostMapping("/data")
    @Operation(summary = "通过学生id查询学生基本信息")
//    @PreAuthorize("@ss.hasPermission('dt:student:query')")
    @PermitAll
    public CommonResult<List<StudentRespVO>> getStudentPage(@RequestBody List<String> studentCodes) {
        List<StudentDO> result = studentService.getStudentList(studentCodes);
        return success(BeanUtils.toBean(result, StudentRespVO.class));
    }

    // 在StudentController中新增以下接口
    @PostMapping("/jp/notify-status")
    @Operation(summary = "接收JP系统推送的报名/结算状态通知")
//    @PreAuthorize("@ss.hasPermission('dt:student:update')")
    @PermitAll // 允许JP系统调用
    public CommonResult<String> receiveJpStatusNotification(
            @Valid @RequestBody JpStatusNotificationReqVO request) {
        log.info("接收JP系统状态通知：enrollId={}, type={}, jpEnrollStatus={}, jpSettlementStatus={}",
                request.getEnrollId(), request.getType(),
                request.getJpEnrollStatus(), request.getJpSettlementStatus());

        studentService.handleJpStatusNotification(request);
        return success("学员状态更新成功");
    }

    // ---------------------- 新增加密接口（无租户验证） ----------------------
    @PostMapping("/jp/notify-status-encrypted")
    @Operation(summary = "接收JP系统推送的加密状态通知（SM4加密）")
    @PermitAll
    public CommonResult<String> receiveEncryptedJpNotification(
            @RequestHeader("tenant-Id") String tenantId, // 从请求头获取，不加密
            @Valid @RequestBody EncryptedJpRequestVO encryptedReq) {
        try {
            // 1. 解密业务数据（仅解密请求体）
            String decryptedJson = SM4Utils.decryptStr(encryptedReq.getEncryptedData());
            log.info("接收加密通知 - tenantId={}, 解密后数据: {}", tenantId, decryptedJson);

            // 2. 转换为原始业务VO
            JpStatusNotificationReqVO request = JSONObject.parseObject(decryptedJson, JpStatusNotificationReqVO.class);
            if (request == null) {
                throw new Exception("解密后数据格式错误");
            }

            // 3. 直接复用原有业务逻辑（不做租户验证）
            studentService.handleJpStatusNotification(request);

            // 4. 返回明文响应
            return CommonResult.success("加密通知处理成功");

        } catch (Exception e) {
            log.warn("加密接口业务异常: {}", e.getMessage());
            return CommonResult.error(500,e.getMessage());
        }

    }
}