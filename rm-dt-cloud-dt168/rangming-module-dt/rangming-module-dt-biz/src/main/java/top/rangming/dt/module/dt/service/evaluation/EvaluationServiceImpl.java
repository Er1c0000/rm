package top.rangming.dt.module.dt.service.evaluation;

import top.rangming.dt.module.dt.dal.dataobject.student.StudentDO;
import top.rangming.dt.module.dt.dal.mysql.student.StudentMapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.stream.Collectors;

import top.rangming.dt.module.dt.controller.admin.evaluation.vo.*;
import top.rangming.dt.module.dt.dal.dataobject.evaluation.EvaluationDO;
import top.rangming.dt.framework.common.pojo.PageResult;
import top.rangming.dt.framework.common.pojo.PageParam;
import top.rangming.dt.framework.common.util.object.BeanUtils;

import top.rangming.dt.module.dt.dal.mysql.evaluation.EvaluationMapper;

import static top.rangming.dt.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.dt.module.dt.enums.ErrorCodeConstants.*;

/**
 * 评价信息 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class EvaluationServiceImpl implements EvaluationService {

    @Resource
    private EvaluationMapper evaluationMapper;

    @Resource
    private StudentMapper studentMapper; // 依赖学生表Mapper
    @Override
    public Long createEvaluation(EvaluationSaveReqVO createReqVO) {
        // 插入
        EvaluationDO evaluation = BeanUtils.toBean(createReqVO, EvaluationDO.class);
        evaluationMapper.insert(evaluation);
        // 返回
        return evaluation.getId();
    }

    @Override
    public void updateEvaluation(EvaluationSaveReqVO updateReqVO) {
        // 校验存在
        validateEvaluationExists(updateReqVO.getId());
        // 更新
        EvaluationDO updateObj = BeanUtils.toBean(updateReqVO, EvaluationDO.class);
        evaluationMapper.updateById(updateObj);
    }

    @Override
    public void deleteEvaluation(Long id) {
        // 校验存在
        validateEvaluationExists(id);
        // 删除
        evaluationMapper.deleteById(id);
    }

    private void validateEvaluationExists(Long id) {
        if (evaluationMapper.selectById(id) == null) {
            throw exception(EVALUATION_NOT_EXISTS);
        }
    }

    @Override
    public EvaluationDO getEvaluation(Long id) {
        return evaluationMapper.selectById(id);
    }

    @Override
    public PageResult<EvaluationDO> getEvaluationPage(EvaluationPageReqVO pageReqVO) {
        // 1. 查询原始评价数据分页结果
        PageResult<EvaluationDO> originalPage = evaluationMapper.selectPage(pageReqVO);

        // 2. 对每条评价数据计算 daysEvaluationAfterSign
        List<EvaluationDO> processedList = originalPage.getList().stream()
                .map(evaluationDO -> {
                    // 复制对象（避免修改原DO，可选）
                    EvaluationDO processedDO = new EvaluationDO();
                    org.springframework.beans.BeanUtils.copyProperties(evaluationDO, processedDO);

                    // 3. 根据 stunum 查询学生的报名时间（applydate）
                    StudentDO student = studentMapper.selectByStuNum(processedDO.getStunum());
                    if (student != null) {
                        // 4. 计算评价时间 - 报名时间的天数差
                        Long days = calculateDays(
                                processedDO.getEvaluatetime(), // 评价时间
                                student.getApplydate()         // 报名时间
                        );
                        processedDO.setDaysEvaluationAfterSign(days.intValue()); // 转为Integer
                        processedDO.setStudentName(student.getStudentName());
                    }
                    return processedDO;
                })
                .collect(Collectors.toList());

        // 5. 封装处理后的分页结果
        return new PageResult<>(
                processedList,
                originalPage.getTotal() // 总条数不变
        );
    }
    private Long calculateDays(LocalDateTime evaluationTime, LocalDateTime applyDate) {
        if (evaluationTime == null || applyDate == null) {
            return null; // 时间缺失时返回null
        }
        return ChronoUnit.DAYS.between(applyDate, evaluationTime);
    }

}