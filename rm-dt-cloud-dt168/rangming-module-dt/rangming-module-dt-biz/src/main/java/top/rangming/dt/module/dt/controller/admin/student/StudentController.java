package top.rangming.dt.module.dt.controller.admin.student;

import com.alibaba.fastjson.JSONObject;
import top.rangming.dt.module.dt.controller.admin.school.vo.SchoolPageReqVO;
import top.rangming.dt.module.dt.controller.admin.school.vo.SchoolRespVO;
import top.rangming.dt.module.dt.dal.dataobject.school.SchoolDO;
import top.rangming.dt.module.dt.dal.dataobject.student.ShCustomerEnroll;
import top.rangming.dt.module.dt.service.school.SchoolService;
import lombok.extern.slf4j.Slf4j;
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
import javax.xml.ws.RequestWrapper;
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

import top.rangming.dt.module.dt.controller.admin.student.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import top.rangming.dt.module.dt.service.student.StudentService;
import top.rangming.dt.module.dt.util.SM4Utils;

@Tag(name = "管理后台 - 学员基本信息")
@RestController
@RequestMapping("/dt168/student")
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
    @PreAuthorize("@ss.hasPermission('dt:student:update')")
    public CommonResult<Boolean> updateStudent(@Valid @RequestBody StudentSaveReqVO updateReqVO) {
        studentService.updateStudent(updateReqVO);
        return success(true);
    }

    @PostMapping("/saveOrUpdate")
    @Operation(summary = "根据enrollId创建或更新学员信息，统一返回记录ID")
    @PreAuthorize("@ss.hasPermission('dt:student:update')")
//    @PermitAll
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
    @PreAuthorize("@ss.hasPermission('dt:student:delete')")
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
    @PreAuthorize("@ss.hasPermission('dt:student:export')")
    @ApiAccessLog(operateType = EXPORT)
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
    @PreAuthorize("@ss.hasPermission('dt:student:query')")
    public CommonResult<List<StudentRespVO>> getStudentPage(@RequestBody List<String> studentCodes) {
        List<StudentDO> result = studentService.getStudentList(studentCodes);
        return success(BeanUtils.toBean(result, StudentRespVO.class));
    }

    // 在StudentController中新增以下接口
    @PostMapping("/jp/notify-status")
    @Operation(summary = "接收JP系统推送的报名/结算状态通知")
    @PreAuthorize("@ss.hasPermission('dt:student:update')")
//    @PermitAll // 允许JP系统调用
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
    // ---------------------- 新增：JP加密报名数据接收接口 ----------------------
    @PostMapping("/jp/receive-enroll-encrypted")
    @Operation(summary = "接收JP系统推送的加密报名数据（SM4加密）")
    //@Parameter(name = "tenant-Id", description = "租户ID（JP系统标识，明文传输）", required = true)
//    @PreAuthorize("@ss.hasPermission('dt:student:create') or @ss.hasPermission('dt:student:update')")
    @PermitAll
    // 生产环境建议叠加IP白名单：@IpAllowList(ips = "${jp.system.allow.ips}")
    public CommonResult<Integer> receiveJpEncryptedEnroll(
            @RequestHeader("tenant-Id") @NotBlank(message = "租户ID不能为空") String tenantId,
            @Valid @RequestBody EncryptedJpRequestVO encryptedReq) {
        try {
            // 1. 解密JP加密数据（SM4算法，十六进制字符串转JSON）
            log.info("接收JP加密报名数据 - tenantId: {}, 加密串长度: {}", tenantId, encryptedReq.getEncryptedData().length());
            String decryptedJson = SM4Utils.decryptStr(encryptedReq.getEncryptedData());
            log.info("解密后JP报名数据 - tenantId: {}, 数据: {}", tenantId, decryptedJson);

            // 2. 转换为ShCustomerEnroll实体（校验数据完整性）
            ShCustomerEnroll jpEnroll = JSONObject.parseObject(decryptedJson, ShCustomerEnroll.class);
            if (jpEnroll == null || jpEnroll.getEnrollId() == null || jpEnroll.getEsEnterpriseId() == null) {
                log.error("JP报名数据格式错误 - 缺少enrollId或EsEnterpriseId，tenantId: {}", tenantId);
                // 使用ErrorCodeConstants定义的错误码，而非直接传字符串
                return CommonResult.error(500, "解密后数据无效：缺少enrollId或es企业id");
            }

            // 3. 校验驾校是否存在（基于EsEnterpriseId）
            SchoolDO school = schoolService.getByEsEnterpriseId(jpEnroll.getEsEnterpriseId());
            if (school == null) {
                log.warn("JP报名数据跳过处理 - 驾校不存在，EsEnterpriseId: {}, enrollId: {}",
                        jpEnroll.getEsEnterpriseId(), jpEnroll.getEnrollId());
                // 使用ErrorCodeConstants定义的错误码
                return CommonResult.error(500,
                        "驾校不存在，无法同步学员数据");
            }

            // 4. 转换为StudentSaveReqVO，复用现有saveOrUpdate逻辑
            StudentSaveReqVO studentReq = convertJpEnrollToStudentReq(jpEnroll, school);
            studentReq.setCreditcode(school.getCreditcode());
            // 5. 调用Service层执行新增/更新，返回学员ID
            Integer studentId = studentService.saveOrUpdateByJpEnroll(studentReq);
            log.info("JP报名数据同步成功 - tenantId: {}, enrollId: {}, 学员ID: {}",
                    tenantId, jpEnroll.getEnrollId(), studentId);

            // 成功返回只包含数据，消息通过全局配置或前端处理
            return CommonResult.success(studentId);
        } catch (Exception e) {
            log.error("处理JP加密报名数据异常 - tenantId: {}", tenantId, e);
            // 异常情况返回错误码和消息
            return CommonResult.error(500,
                    "同步失败：" + e.getMessage());
        }
    }

    /**
     * 辅助方法：将JP的ShCustomerEnroll转换为DT的StudentSaveReqVO
     */
    private StudentSaveReqVO convertJpEnrollToStudentReq(ShCustomerEnroll jpEnroll, SchoolDO school) {
        StudentSaveReqVO reqVO = new StudentSaveReqVO();
        // 1. 核心关联字段
        reqVO.setEnrollId(jpEnroll.getEnrollId());
        //reqVO.setCreditcode(jpEnroll.getEsEnterpriseId());
        reqVO.setSchoolName(school.getSchoolname()); // 补充驾校名称（冗余存储）

        // 2. 基本信息映射
        reqVO.setStudentName(jpEnroll.getName());
        reqVO.setStunum(jpEnroll.getSid());
        reqVO.setCardType(jpEnroll.getCardType() != null ? jpEnroll.getCardType().toString() : null);
        reqVO.setCardNumber(jpEnroll.getIdCard());
        reqVO.setNationality(jpEnroll.getNationality());
        reqVO.setSex(jpEnroll.getSex() != null ? jpEnroll.getSex().intValue() : null);
        reqVO.setPhone(jpEnroll.getPhone());
        reqVO.setAddress(jpEnroll.getAddress());
        reqVO.setPhoto(jpEnroll.getPhoto());
        reqVO.setStatus(1);
        reqVO.setCardType("身份证");
        reqVO.setSyncStatus(0);
        reqVO.setPayStatus(0);

        // 3. 业务信息映射
        reqVO.setBusitype(jpEnroll.getBusiType() != null ? Integer.parseInt(jpEnroll.getBusiType()) : null);
        reqVO.setDrilicnum(jpEnroll.getDrilicnum());
        reqVO.setPerdritype(jpEnroll.getPerdriType());
        reqVO.setTraintype(jpEnroll.getTrainType());
        reqVO.setApplyFee(jpEnroll.getAmount());
        reqVO.setApplydate(jpEnroll.getCreateTime());
        reqVO.setCreateTime(jpEnroll.getCreateTime());


        // 4. 状态映射（复用handleJpStatusNotification的状态逻辑）
        reqVO.setType(mapTransferFlag(jpEnroll.getTransferFlag())); //默认首次
        reqVO.setPayStatus(0); // 默认未支付


        return reqVO;
    }
    /**
     * 辅助方法：转学标志映射（JP transferFlag → DT type）
     */
    private Integer mapTransferFlag(String transferFlag) {
        return "1".equals(transferFlag) ? 2 : ("2".equals(transferFlag) ? 1 : null);
    }

}