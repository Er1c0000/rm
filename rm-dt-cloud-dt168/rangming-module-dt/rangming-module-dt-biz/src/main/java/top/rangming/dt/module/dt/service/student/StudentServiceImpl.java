package top.rangming.dt.module.dt.service.student;

import cn.hutool.core.bean.BeanUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.transaction.annotation.Transactional;
import top.rangming.dt.module.dt.util.SecureApiHelper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import org.springframework.util.CollectionUtils;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDateTime;
import java.util.*;
import top.rangming.dt.module.dt.controller.admin.student.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.module.dt.dal.mysql.student.StudentMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.module.dt.enums.ErrorCodeConstants.*;
import java.util.stream.Collectors;

/**
 * 学员基本信息 Service 实现类
 *
 * @author KB
 */
@Service
@Validated
@Slf4j
public class StudentServiceImpl implements StudentService {

    @Resource
    private StudentMapper studentMapper;

    @Override
    public Integer createStudent(StudentSaveReqVO createReqVO) {
        // 插入
        StudentDO student = BeanUtils.toBean(createReqVO, StudentDO.class);

        //定义一个localdatetime类型的变量time，用当前时间赋值
        LocalDateTime time = LocalDateTime.now();

       //赋值applydate
        student.setApplydate(time);
        log.info("time: " + time);
        studentMapper.insert(student);
        // 返回
        return student.getId();
    }

    // 新增：根据enrollId查询学员
    @Override
    public StudentDO getByEnrollId(String enrollId) {
        return studentMapper.selectOne(
                new LambdaQueryWrapper<StudentDO>()
                        .eq(StudentDO::getEnrollId, enrollId)
        );
    }

    @Override
    public void updateStudent(StudentSaveReqVO updateReqVO) {
        // 校验存在
        validateStudentExists(updateReqVO.getId());
        // 更新
        StudentDO updateObj = BeanUtils.toBean(updateReqVO, StudentDO.class);

        //定义一个localdatetime类型的变量time，用当前时间赋值
        LocalDateTime time = LocalDateTime.now();
        log.info("time: " + time);
        //赋值applydate
        updateObj.setApplydate(time);
        studentMapper.updateById(updateObj);
    }

    @Override
    public void deleteStudent(Integer id) {
        // 校验存在
        validateStudentExists(id);
        // 删除
        studentMapper.deleteById(id);
    }

    private void validateStudentExists(Integer id) {
        if (studentMapper.selectById(id) == null) {
            throw exception(STUDENT_NOT_EXISTS);
        }
    }

    @Override
    public StudentDO getStudent(Integer id) {

        StudentDO studentDO = studentMapper.selectOne(
                new LambdaQueryWrapper<StudentDO>()
                        .eq(StudentDO::getId, id)
        );
        if(null == studentDO){
            throw exception(STUDENT_NOT_EXISTS);
        }
        return studentDO;
    }

    @Override
    public PageResult<StudentDO> getStudentPage(StudentPageReqVO pageReqVO) {
        return studentMapper.selectPage(pageReqVO);
    }


//    @Override
//    public PageResult<StudentDO> getStudentPage(StudentPageReqVO pageReqVO) {
//        // 1. 获取学生分页数据
//        PageResult<StudentDO> pageResult = studentMapper.selectPage(pageReqVO);
//
//        // 2. 遍历每个学生，获取对应的交易数据
//        if (pageResult.getList() != null && !pageResult.getList().isEmpty()) {
//            ObjectMapper objectMapper = new ObjectMapper();
//
//            for (StudentDO student : pageResult.getList()) {
//                // 假设学生实体中有enrollId字段用于查询JP系统
//                String enrollId = student.getEnrollId();
//                log.info("处理学生ID: {}, enrollId: {}", student.getId(), enrollId);
//
//                if (enrollId == null || enrollId.trim().isEmpty()) {
//                    log.warn("学生ID: {} 没有enrollId，跳过JP系统查询", student.getId());
//                    continue;
//                }
//
//                try {
//                    // 2.1 构建查询参数
//                    Map<String, Object> paramMap = new HashMap<>();
//                    paramMap.put("enrollId", enrollId);
//                    // 可以根据需要添加分页参数，如页码、每页条数
//                    paramMap.put("pageNum", 1);
//                    paramMap.put("pageSize", 100);
//
//                    String jsonBody = objectMapper.writeValueAsString(paramMap);
//
//
//                    // 2.4 调用JP系统获取结算记录
//                    String enrollUrl = "https://jp.rangming.top/webServer/api/customerEnroll/getCustomerEnrollPageList";
//                    String enrollResponse = SecureApiHelper.doPost(enrollUrl, jsonBody);
//                    log.info("学生ID: {} 的报名记录数据: {}", student.getId(), enrollResponse);
//
//                    // 2.2 调用JP系统获取支付记录
//                    String payRecUrl = "https://jp.rangming.top/webServer/api/custPayrec/getCustPayrecPageList";
//                    String payRecResponse = SecureApiHelper.doPost(payRecUrl, jsonBody);
//                    log.info("学生ID: {} 的支付记录数据: {}", student.getId(), payRecResponse);
//
//                    // 2.3 调用JP系统获取结算记录
//                    String settleUrl = "https://jp.rangming.top/webServer/api/custSettle/getCustSettlePageList";
//                    String settleResponse = SecureApiHelper.doPost(settleUrl, jsonBody);
//                    log.info("学生ID: {} 的结算记录数据: {}", student.getId(), settleResponse);
//
//                    // 注意：这里只是打印数据，后续你可以根据实际返回结构
//                    // 将数据设置到StudentDO或专门的VO对象中
//                } catch (Exception e) {
//                    log.error("获取学生ID: {} 的JP系统交易数据失败", student.getId(), e);
//                    // 可以选择继续处理下一个学生或抛出异常
//                }
//            }
//        }
//
//        return pageResult;
//    }


    @Override
    public PageResult<StudentRespVO> getStudentPageNew(StudentPageReqVO pageReqVO) {
        // 1. 查询数据库获取学生分页数据（DO对象）
        PageResult<StudentDO> doPageResult = studentMapper.selectPage(pageReqVO);
        //打印pageReqVO的creditcode
//        log.info("处理学生creditcode: {}", pageReqVO.getCreditcode());
        //打印 数据
        //打印学生数量
//        log.info("处理学生数量: {}", doPageResult.getTotal());
//        log.info("处理学生分页数据: {}", doPageResult);

        // 2. 转换为RespVO并复制基础字段
        List<StudentRespVO> respVOList = doPageResult.getList().stream()
                .map(studentDO -> {
                    // 复制DO中的数据库字段到RespVO
                    StudentRespVO respVO = new StudentRespVO();
                    BeanUtil.copyProperties(studentDO, respVO);
                    return respVO;
                })
                .collect(Collectors.toList());

        // 3. 调用外部接口获取关联数据并封装到RespVO
        if (!respVOList.isEmpty()) {
            ObjectMapper objectMapper = new ObjectMapper();
            // 忽略JSON中未知字段，避免解析失败
            objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);

            for (StudentRespVO respVO : respVOList) {
                String enrollId = respVO.getEnrollId();
//                log.info("处理学生ID: {}, enrollId: {}", respVO.getId(), enrollId);

                if (enrollId == null || enrollId.trim().isEmpty()) {
                    log.warn("学生ID: {} 没有enrollId，跳过JP系统查询", respVO.getId());
                    continue;
                }

                try {
                    // 构建查询参数
                    Map<String, Object> paramMap = new HashMap<>(3);
                    paramMap.put("enrollId", enrollId);
//                    paramMap.put("pageNum", 1);
//                    paramMap.put("pageSize", 100);
                    String jsonBody = objectMapper.writeValueAsString(paramMap);

                    // 3.1 解析报名信息
                    String enrollUrl = "https://jp.rangming.top/webServer/api/customerEnroll/getCustomerEnrollPageList";
                    String enrollResponse = SecureApiHelper.doPost(enrollUrl, jsonBody);
                    //log.info("学生ID: {} 的报名记录数据: {}", respVO.getId(), enrollResponse);
                    EnrollInfoVO enrollInfo = parseEnrollInfo(enrollResponse, objectMapper);
                    respVO.setEnrollInfo(enrollInfo);

                    // 3.2 解析支付记录
                    String payRecUrl = "https://jp.rangming.top/webServer/api/custPayrec/getCustPayrecPageList";
                    String payRecResponse = SecureApiHelper.doPost(payRecUrl, jsonBody);
                    //log.info("学生ID: {} 的支付记录数据: {}", respVO.getId(), payRecResponse);
                    List<PayRecordVO> payRecords = parsePayRecords(payRecResponse, objectMapper);
                    respVO.setPayRecords(payRecords);

                    // 3.3 解析结算记录
                    String settleUrl = "https://jp.rangming.top/webServer/api/custSettle/getCustSettlePageList";
                    String settleResponse = SecureApiHelper.doPost(settleUrl, jsonBody);
                    log.info("学生ID: {} 的结算记录数据: {}", respVO.getId(), settleResponse);
                    List<SettleRecordVO> settleRecords = parseSettleRecords(settleResponse, objectMapper);
                    //打印结算记录的settleDatetime字段和planDatetime字段
                    for (SettleRecordVO settleRecord : settleRecords) {
                        log.info("处理学生ID: {}, 结算记录的planDatetime: {}", respVO.getId(), settleRecord.getPlanDatetime());
                        log.info("处理学生ID: {}, 结算记录的settleDatetime: {}", respVO.getId(), settleRecord.getSettleDatetime());
                    }
                    respVO.setSettleRecords(settleRecords);

                } catch (Exception e) {
                    log.error("获取学生ID: {} 的JP系统交易数据失败", respVO.getId(), e);
                    // 异常不中断，继续处理下一个学生
                }
            }
        }

        // 4. 构建并返回包含完整数据的分页结果
        return new PageResult<>(respVOList, doPageResult.getTotal());
    }

    /**
     * 解析报名信息JSON响应
     */
    private EnrollInfoVO parseEnrollInfo(String response, ObjectMapper objectMapper) throws JsonProcessingException {
        JsonNode rootNode = objectMapper.readTree(response);
        JsonNode rowsNode = rootNode.get("rows");

        if (rowsNode != null && rowsNode.isArray() && rowsNode.size() > 0) {
            JsonNode firstRow = rowsNode.get(0);
            EnrollInfoVO enrollInfo = new EnrollInfoVO();

            // 基础报名信息
            enrollInfo.setStatus(firstRow.has("status") ? firstRow.get("status").asInt() : null);
            enrollInfo.setSid(firstRow.has("enrollId") ? firstRow.get("enrollId").asText() : null);
            enrollInfo.setAmount(firstRow.has("amount") ? firstRow.get("amount").asInt() : null);

            // 解析详情列表
            List<EnrollDetailVO> details = new ArrayList<>();
            JsonNode detailsNode = firstRow.get("details");
            if (detailsNode != null && detailsNode.isArray()) {
                for (JsonNode detail : detailsNode) {
                    EnrollDetailVO detailVO = new EnrollDetailVO();
                    detailVO.setEnrollDetailId(detail.has("enrollDetailId") ? detail.get("enrollDetailId").asInt() : null);
                    detailVO.setAmount(detail.has("amount") ? detail.get("amount").asInt() : null);
                    detailVO.setCoursenameDetail(detail.has("coursenameDetail") ? detail.get("coursenameDetail").asText() : null);
                    detailVO.setCarType(detail.has("carType") ? detail.get("carType").asText() : null);
                    detailVO.setPaytime(detail.has("paytime") ? detail.get("paytime").asLong() : null);
                    details.add(detailVO);
                }
            }
            enrollInfo.setDetails(details);
            return enrollInfo;
        }
        return null;
    }

    /**
     * 解析支付记录JSON响应
     */
    private List<PayRecordVO> parsePayRecords(String response, ObjectMapper objectMapper) throws JsonProcessingException {
        List<PayRecordVO> payRecords = new ArrayList<>();
        JsonNode rootNode = objectMapper.readTree(response);
        JsonNode rowsNode = rootNode.get("rows");

        if (rowsNode != null && rowsNode.isArray()) {
            for (JsonNode row : rowsNode) {
                PayRecordVO payRecord = new PayRecordVO();
                payRecord.setPaytime(row.has("paytime") ? row.get("paytime").asLong() : null);
                payRecord.setAmount(row.has("amount") ? row.get("amount").asInt() : null);
                payRecord.setPaytype(row.has("paytype") ? row.get("paytype").asText() : null);
                payRecord.setPayforUsername(row.has("payforUsername") ? row.get("payforUsername").asText() : null);
                payRecord.setPayforIdcard(row.has("payforIdcard") ? row.get("payforIdcard").asText() : null);
                payRecords.add(payRecord);
            }
        }
        return payRecords;
    }

    /**
     * 解析结算记录JSON响应
     */
    private List<SettleRecordVO> parseSettleRecords(String response, ObjectMapper objectMapper) throws JsonProcessingException {
        List<SettleRecordVO> settleRecords = new ArrayList<>();
        JsonNode rootNode = objectMapper.readTree(response);
        JsonNode rowsNode = rootNode.get("rows");

        if (rowsNode != null && rowsNode.isArray()) {
            for (JsonNode row : rowsNode) {
                SettleRecordVO settleRecord = new SettleRecordVO();
                settleRecord.setPlanId(row.has("planId") ? row.get("planId").asInt() : null);
                settleRecord.setPlanDatetime(row.has("planDatetime") ? row.get("planDatetime").asLong() : null);
                settleRecord.setSettleDatetime(row.has("settleDatetime") ? row.get("settleDatetime").asLong() : null);
                settleRecord.setAmount(row.has("amount") ? row.get("amount").asInt() : null);
                settleRecord.setJsAccname(row.has("jsAccname") ? row.get("jsAccname").asText() : null);
                settleRecord.setJsAccno(row.has("jsAccno") ? row.get("jsAccno").asText() : null);
                settleRecords.add(settleRecord);
            }
        }
        return settleRecords;
    }

    @Override
    public List<StudentDO> getStudentList(List<String> studentCodes) {
        // 1. 防御式检查：如果传入列表为空，直接返回空列表
        if (CollectionUtils.isEmpty(studentCodes)) {
            return Collections.emptyList();
        }

        // 2. 构造 LambdaQueryWrapper，使用 in 查询
        List<StudentDO> students = studentMapper.selectList(
                new LambdaQueryWrapper<StudentDO>().in(StudentDO::getStunum, studentCodes)
        );


        // 3. 调用 ServiceImpl 提供的 list(...) 方法
        return students;
    }
    @Override
    public Long countAllStudents(String[] creditcodeArray){
        QueryWrapper<StudentDO> wrapper = new QueryWrapper<>();

        if (creditcodeArray != null && creditcodeArray.length > 0) {
            // 条件查询：统计inscode数组匹配的学校数量
            wrapper.in("creditcode", creditcodeArray);
        }

        // 无inscode参数或数组为空时统计所有学校
        return studentMapper.selectCount(wrapper);
    }
    // 在StudentServiceImpl中新增以下实现
    @Override
    @Transactional(rollbackFor = Exception.class)
    public void handleJpStatusNotification(JpStatusNotificationReqVO request) {
        // 1. 根据enrollId查询学员
        StudentDO student = getByEnrollId(request.getEnrollId());
        if (student == null) {
            log.error("JP状态推送失败：未查询到学员（enrollId={}）", request.getEnrollId());
            try {
                throw new Exception("未查询到报名订单号对应的学员：" + request.getEnrollId());
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        // 2. 根据通知类型处理状态更新
        if (request.getType() == 1) {
            handleJpEnrollStatus(student, request.getJpEnrollStatus());
        } else if (request.getType() == 2) {
            handleJpSettlementStatus(student, request.getJpSettlementStatus());
        } else {
            try {
                throw new Exception("通知类型无效，仅支持1（报名状态）或2（结算状态）");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        // 3. 更新数据库
        StudentDO updateDO = new StudentDO();
        updateDO.setId(student.getId());
        updateDO.setStatus(student.getStatus());
        updateDO.setPayStatus(student.getPayStatus());
        updateDO.setUpdateTime(LocalDateTime.now());
        updateDO.setUpdater("JP_SYSTEM");
        studentMapper.updateById(updateDO);
    }

    /**
     * 处理JP报名状态映射
     */
    private void handleJpEnrollStatus(StudentDO student, Integer jpEnrollStatus) {
        if (jpEnrollStatus == null) {
            try {
                throw new Exception("JP报名状态不能为空（type=1时必填）");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        switch (jpEnrollStatus) {
            case 1: // 资料填报中
                student.setStatus(1); // 已填报名信息
                break;
            case 2: // 填报完成
                student.setStatus( 1); // 已填报名信息
                break;
            case 3: // 部分支付
                student.setStatus( 2); // 已报名
                student.setPayStatus( 1); // 部分付款
                break;
            case 4: // 支付完成
                student.setStatus( 2); // 已报名
                student.setPayStatus( 2); // 已付款
                break;
            case 5: // 培训完成
                student.setStatus( 4); // 已结业
                break;
            case 6: // 退学
                student.setStatus( 5); // 已退学
                student.setPayStatus( 4); // 已退款
                break;
            default:
                try {
                    throw new Exception("无效的JP报名状态：" + jpEnrollStatus);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
        }
    }

    /**
     * 处理JP结算状态映射
     */
    private void handleJpSettlementStatus(StudentDO student, Integer jpSettlementStatus) {
        if (jpSettlementStatus == null) {
            try {
                throw new Exception("JP结算状态不能为空（type=2时必填）");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        switch (jpSettlementStatus) {
            case 2: // 部分结算
                student.setPayStatus( 5); // 资金冻结中
                break;

            case 3: // 结算完成
                student.setPayStatus(6); // 资金解冻完毕
                break;
            default:
                try {
                    throw new Exception("无效的JP结算状态：" + jpSettlementStatus);
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
        }
    }


    // ---------------------- 新增：JP报名数据同步实现 ----------------------
    @Override
    @Transactional(rollbackFor = Exception.class)
    public Integer saveOrUpdateByJpEnroll(StudentSaveReqVO reqVO) {
        // 1. 校验enrollId有效性（JP系统唯一标识）
        if (reqVO.getEnrollId() == null || reqVO.getEnrollId().trim().isEmpty()) {

            log.error("JP报名数据同步失败：enrollId为空");
            try {
                throw new Exception("JP报名数据同步失败：enrollId为空");
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }

        // 2. 查询是否已存在该enrollId对应的学员
        StudentDO existingStudent = getByEnrollId(reqVO.getEnrollId());
        if (existingStudent != null) {
            // 3. 存在则更新（保留原有ID，覆盖其他字段）
            log.info("JP报名数据同步-更新学员，enrollId: {}, 原有ID: {}", reqVO.getEnrollId(), existingStudent.getId());
            reqVO.setId(existingStudent.getId());
            // 强制更新时间为当前时间（标记为JP系统同步更新）
            reqVO.setUpdateTime(LocalDateTime.now());
            reqVO.setUpdater("JP_SYSTEM");
            updateStudent(reqVO);
            return existingStudent.getId();
        } else {
            // 4. 不存在则新增（补充创建时间和创建人）
            log.info("JP报名数据同步-新增学员，enrollId: {}", reqVO.getEnrollId());
            //reqVO.setCreateTime(LocalDateTime.now());
            reqVO.setCreator("JP_SYSTEM");
            return createStudent(reqVO);
        }
    }


}