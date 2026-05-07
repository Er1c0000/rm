package top.rangming.gs.dt169.service.accident;

import top.rangming.gs.framework.mybatis.core.query.LambdaQueryWrapperX;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import javax.annotation.Resource;

import org.springframework.util.StringUtils;
import org.springframework.validation.annotation.Validated;

import java.util.*;
import top.rangming.gs.dt169.controller.admin.accident.vo.AccidentPageReqVO;
import top.rangming.gs.dt169.controller.admin.accident.vo.AccidentRateQueryReqVO;
import top.rangming.gs.dt169.controller.admin.accident.vo.AccidentRateStatRespVO;
import top.rangming.gs.dt169.controller.admin.accident.vo.AccidentSaveReqVO;
import top.rangming.gs.dt169.dal.dataobject.accident.AccidentDO;
import top.rangming.gs.framework.common.pojo.PageResult;
import top.rangming.gs.framework.common.util.object.BeanUtils;

import top.rangming.gs.dt169.dal.mysql.accident.AccidentMapper;

import static top.rangming.gs.framework.common.exception.util.ServiceExceptionUtil.exception;
import static top.rangming.gs.dt169.enums.ErrorCodeConstants.*;

/**
 * 交通违法和事故 Service 实现类
 *
 * @author adminRm01
 */
@Service
@Validated
@Slf4j
public class AccidentServiceImpl implements AccidentService {

    @Resource
    private AccidentMapper accidentMapper;

    @Override
    public Integer createAccident(AccidentSaveReqVO createReqVO) {
        // 插入
        AccidentDO accident = BeanUtils.toBean(createReqVO, AccidentDO.class);
        accidentMapper.insert(accident);
        // 返回
        return accident.getId();
    }

    @Override
    public void updateAccident(AccidentSaveReqVO updateReqVO) {
        // 校验存在
        validateAccidentExists(updateReqVO.getId());
        // 更新
        AccidentDO updateObj = BeanUtils.toBean(updateReqVO, AccidentDO.class);
        accidentMapper.updateById(updateObj);
    }

    @Override
    public void deleteAccident(Integer id) {
        // 校验存在
        validateAccidentExists(id);
        // 删除
        accidentMapper.deleteById(id);
    }

    private void validateAccidentExists(Integer id) {
        if (accidentMapper.selectById(id) == null) {
            throw exception(ACCIDENT_NOT_EXISTS);
        }
    }

    @Override
    public AccidentDO getAccident(Integer id) {
        return accidentMapper.selectById(id);
    }

    @Override
    public PageResult<AccidentDO> getAccidentPage(AccidentPageReqVO pageReqVO) {
        return accidentMapper.selectPage(pageReqVO);
    }


    @Override
    public AccidentRateStatRespVO queryAccidentRates(AccidentRateQueryReqVO queryReqVO) {
        // 准备违法率和事故率的结果列表（与months顺序严格对应）
        List<Double> violateRates = new ArrayList<>(queryReqVO.getMonths().size());
        List<Double> accidentRates = new ArrayList<>(queryReqVO.getMonths().size());

        // 遍历前端传入的每个月份，依次查询数据
        for (String targetMonth : queryReqVO.getMonths()) {
            // 1. 构建查询条件：匹配驾校ID和年月
            AccidentDO accident = accidentMapper.selectOne(new LambdaQueryWrapperX<AccidentDO>()
                    .eq(AccidentDO::getSchoolId, queryReqVO.getSchoolId()) // 注意：这里字段名需与DO类一致
                    .eq(AccidentDO::getMonth, targetMonth) // 匹配表中的year_month字段（如"2025年4月"）
                    .last("LIMIT 1") // 确保只返回一条记录
            );

            // 2. 处理违法率（默认0.0，存在数据则去除百分号并转换为数字）
            double violateRate = 0.0;
            if (accident != null && StringUtils.hasText(accident.getRateOfViolation())) {
                try {
                    // 去除百分号并转换（如"2.48%" → 2.48）
                    violateRate = Double.parseDouble(accident.getRateOfViolation().replace("%", ""));
                } catch (NumberFormatException e) {
                    // 异常处理：若格式错误，默认0.0
                    log.warn("解析违法率失败，schoolId={}, month={}, 原始值={}",
                            queryReqVO.getSchoolId(), targetMonth, accident.getRateOfViolation());
                }
            }
            violateRates.add(violateRate);

            // 3. 处理事故率（逻辑同上）
            double accidentRate = 0.0;
            if (accident != null && StringUtils.hasText(accident.getRateOfAccident())) {
                try {
                    accidentRate = Double.parseDouble(accident.getRateOfAccident().replace("%", ""));
                } catch (NumberFormatException e) {
                    log.warn("解析事故率失败，schoolId={}, month={}, 原始值={}",
                            queryReqVO.getSchoolId(), targetMonth, accident.getRateOfAccident());
                }
            }
            accidentRates.add(accidentRate);
        }

        // 构建返回结果（优化后）
        AccidentRateStatRespVO result = new AccidentRateStatRespVO();
// 违法率数据
        result.setViolateRate(AccidentRateStatRespVO.RateData.builder()
                .label("违法率")
                .data(violateRates)
                .build());
// 事故率数据
        result.setAccidentRate(AccidentRateStatRespVO.RateData.builder()
                .label("事故率")
                .data(accidentRates)
                .build());
        return result;
    }

}