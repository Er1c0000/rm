package top.rangming.gs.dt169.service.qualityevaluation;

import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import java.util.stream.Collectors;

import top.rangming.gs.dt169.controller.admin.qualityevaluation.vo.PassRateReqVO;
import top.rangming.gs.dt169.controller.admin.qualityevaluation.vo.PassRateRespVO;
import top.rangming.gs.dt169.controller.admin.qualityevaluation.vo.QualityEvaluationPageReqVO;
import top.rangming.gs.dt169.controller.admin.qualityevaluation.vo.QualityEvaluationSaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.qualityevaluation.QualityEvaluationDO;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.util.object.BeanUtils;

import top.rangming.gs.dt169.dal.mysql.qualityevaluation.QualityEvaluationMapper;

import static top.rangming.gs.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.gs.dt169.enums.ErrorCodeConstants.*;

/**
 * 质量信誉考核 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
public class QualityEvaluationServiceImpl implements QualityEvaluationService {

    @Resource
    private QualityEvaluationMapper qualityEvaluationMapper;


    // 固定6种考试类型（根据实际业务调整）
    private static final List<String> FIXED_TYPES = Arrays.asList(
            "科一", "科二", "科三", "科四",
            "大车科二", "大车科三"
    );


    @Override
    public PassRateRespVO getPassRateBySchoolAndMonths(PassRateReqVO reqVO) {
        // 1. 数据库查询：按驾校ID和月份数组过滤
        QueryWrapper<QualityEvaluationDO> queryWrapper = new QueryWrapper<>();
        queryWrapper.eq("school_id", reqVO.getSchoolId());
        queryWrapper.in("month", reqVO.getMonths());
        List<QualityEvaluationDO> dbDataList = qualityEvaluationMapper.selectList(queryWrapper);

        // 2. 构建缓存：month -> (type -> passRate)，方便快速查询
        Map<String, Map<String, Double>> monthTypeRateMap = new HashMap<>();
        for (QualityEvaluationDO data : dbDataList) {
            // 处理百分比字符串（去除%并转为数字）
            double passRate = 0.0;
            if (StrUtil.isNotBlank(data.getPassRate())) {
                passRate = Double.parseDouble(data.getPassRate().replace("%", ""));
            }
            // 按月份分组，每个月份下再按类型存通过率
            monthTypeRateMap.computeIfAbsent(data.getMonth(), k -> new HashMap<>())
                    .put(data.getType(), passRate);
        }

        // 3. 生成6种固定类型的响应数据
        List<PassRateRespVO.MonthDataVO> monthDataList = FIXED_TYPES.stream().map(type -> {
            PassRateRespVO.MonthDataVO monthData = new PassRateRespVO.MonthDataVO();
            monthData.setLabel(type);
            // 按传入的月份顺序生成数据（无数据则填0）
            List<Double> rateData = reqVO.getMonths().stream()
                    .map(month -> monthTypeRateMap.getOrDefault(month, new HashMap<>())
                            .getOrDefault(type, 0.0))
                    .collect(Collectors.toList());
            monthData.setData(rateData);
            return monthData;
        }).collect(Collectors.toList());

        // 4. 封装返回结果
        PassRateRespVO result = new PassRateRespVO();
        result.setMonthdata(monthDataList);
        return result;
    }




    @Override
    public Integer createQualityEvaluation(QualityEvaluationSaveReqVO createReqVO) {
        // 插入
        QualityEvaluationDO qualityEvaluation = BeanUtils.toBean(createReqVO, QualityEvaluationDO.class);
        qualityEvaluationMapper.insert(qualityEvaluation);
        // 返回
        return qualityEvaluation.getId();
    }

    @Override
    public void updateQualityEvaluation(QualityEvaluationSaveReqVO updateReqVO) {
        // 校验存在
        validateQualityEvaluationExists(updateReqVO.getId());
        // 更新
        QualityEvaluationDO updateObj = BeanUtils.toBean(updateReqVO, QualityEvaluationDO.class);
        qualityEvaluationMapper.updateById(updateObj);
    }

    @Override
    public void deleteQualityEvaluation(Integer id) {
        // 校验存在
        validateQualityEvaluationExists(id);
        // 删除
        qualityEvaluationMapper.deleteById(id);
    }

    private void validateQualityEvaluationExists(Integer id) {
        if (qualityEvaluationMapper.selectById(id) == null) {
            throw exception(QUALITY_EVALUATION_NOT_EXISTS);
        }
    }

    @Override
    public QualityEvaluationDO getQualityEvaluation(Integer id) {
        return qualityEvaluationMapper.selectById(id);
    }

    @Override
    public PageResult<QualityEvaluationDO> getQualityEvaluationPage(QualityEvaluationPageReqVO pageReqVO) {
        return qualityEvaluationMapper.selectPage(pageReqVO);
    }

}