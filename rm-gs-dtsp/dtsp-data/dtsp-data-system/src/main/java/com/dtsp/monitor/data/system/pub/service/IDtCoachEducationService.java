package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtCoachEducation;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 教练员年度再教育汇总Service接口
 * 
 * @author sh
 * @date 2024-12-29
 */
public interface IDtCoachEducationService extends IService<DtCoachEducation>
{
    /**
     * 查询教练员年度再教育汇总
     * 
     * @param eduid 教练员年度再教育汇总主键
     * @return 教练员年度再教育汇总
     */
    public DtCoachEducation selectDtCoachEducationByEduid(Long eduid);

    /**
     * 查询教练员年度再教育汇总列表
     * 
     * @param dtCoachEducation 教练员年度再教育汇总
     * @return 教练员年度再教育汇总集合
     */
    public List<DtCoachEducation> selectDtCoachEducationList(DtCoachEducation dtCoachEducation);

    /**
     * 新增教练员年度再教育汇总
     * 
     * @param dtCoachEducation 教练员年度再教育汇总
     * @return 结果
     */
    public int insertDtCoachEducation(DtCoachEducation dtCoachEducation);

    /**
     * 修改教练员年度再教育汇总
     * 
     * @param dtCoachEducation 教练员年度再教育汇总
     * @return 结果
     */
    public int updateDtCoachEducation(DtCoachEducation dtCoachEducation);

    /**
     * 批量删除教练员年度再教育汇总
     * 
     * @param eduids 需要删除的教练员年度再教育汇总主键集合
     * @return 结果
     */
    public int deleteDtCoachEducationByEduids(String eduids);

    /**
     * 删除教练员年度再教育汇总信息
     * 
     * @param eduid 教练员年度再教育汇总主键
     * @return 结果
     */
    public int deleteDtCoachEducationByEduid(Long eduid);
}
