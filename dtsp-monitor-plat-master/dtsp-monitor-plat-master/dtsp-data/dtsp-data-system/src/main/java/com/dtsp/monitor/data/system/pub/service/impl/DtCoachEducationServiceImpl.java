package com.dtsp.monitor.data.system.pub.service.impl;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtCoachEducationMapper;
import com.dtsp.monitor.data.system.pub.domain.DtCoachEducation;
import com.dtsp.monitor.data.system.pub.service.IDtCoachEducationService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 教练员年度再教育汇总Service业务层处理
 * 
 * @author sh
 * @date 2024-12-29
 */
@Service
public class DtCoachEducationServiceImpl extends ServiceImpl<DtCoachEducationMapper, DtCoachEducation> implements IDtCoachEducationService
{
    @Autowired
    private DtCoachEducationMapper dtCoachEducationMapper;

    /**
     * 查询教练员年度再教育汇总
     * 
     * @param eduid 教练员年度再教育汇总主键
     * @return 教练员年度再教育汇总
     */
    @Override
    public DtCoachEducation selectDtCoachEducationByEduid(Long eduid)
    {
        return dtCoachEducationMapper.selectDtCoachEducationByEduid(eduid);
    }

    /**
     * 查询教练员年度再教育汇总列表
     * 
     * @param dtCoachEducation 教练员年度再教育汇总
     * @return 教练员年度再教育汇总
     */
    @Override
    public List<DtCoachEducation> selectDtCoachEducationList(DtCoachEducation dtCoachEducation)
    {
        return dtCoachEducationMapper.selectDtCoachEducationList(dtCoachEducation);
    }

    /**
     * 新增教练员年度再教育汇总
     * 
     * @param dtCoachEducation 教练员年度再教育汇总
     * @return 结果
     */
    @Override
    public int insertDtCoachEducation(DtCoachEducation dtCoachEducation)
    {
        dtCoachEducation.setCreateTime(LocalDateTime.now());
        return dtCoachEducationMapper.insertDtCoachEducation(dtCoachEducation);
    }

    /**
     * 修改教练员年度再教育汇总
     * 
     * @param dtCoachEducation 教练员年度再教育汇总
     * @return 结果
     */
    @Override
    public int updateDtCoachEducation(DtCoachEducation dtCoachEducation)
    {
        dtCoachEducation.setUpdateTime(LocalDateTime.now());
        return dtCoachEducationMapper.updateDtCoachEducation(dtCoachEducation);
    }

    /**
     * 批量删除教练员年度再教育汇总
     * 
     * @param eduids 需要删除的教练员年度再教育汇总主键
     * @return 结果
     */
    @Override
    public int deleteDtCoachEducationByEduids(String eduids)
    {
        return dtCoachEducationMapper.deleteDtCoachEducationByEduids(Convert.toStrArray(eduids));
    }

    /**
     * 删除教练员年度再教育汇总信息
     * 
     * @param eduid 教练员年度再教育汇总主键
     * @return 结果
     */
    @Override
    public int deleteDtCoachEducationByEduid(Long eduid)
    {
        return dtCoachEducationMapper.deleteDtCoachEducationByEduid(eduid);
    }
}
