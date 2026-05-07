package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtCoachEdudtl;
import com.baomidou.mybatisplus.extension.service.IService;

/**
 * 教练员年度再教育明细Service接口
 * 
 * @author sh
 * @date 2024-12-29
 */
public interface IDtCoachEdudtlService extends IService<DtCoachEdudtl>
{
    /**
     * 查询教练员年度再教育明细
     * 
     * @param eduid 教练员年度再教育明细主键
     * @return 教练员年度再教育明细
     */
    public DtCoachEdudtl selectDtCoachEdudtlByEduid(Long eduid);

    /**
     * 查询教练员年度再教育明细列表
     * 
     * @param dtCoachEdudtl 教练员年度再教育明细
     * @return 教练员年度再教育明细集合
     */
    public List<DtCoachEdudtl> selectDtCoachEdudtlList(DtCoachEdudtl dtCoachEdudtl);

    /**
     * 新增教练员年度再教育明细
     * 
     * @param dtCoachEdudtl 教练员年度再教育明细
     * @return 结果
     */
    public int insertDtCoachEdudtl(DtCoachEdudtl dtCoachEdudtl);

    /**
     * 修改教练员年度再教育明细
     * 
     * @param dtCoachEdudtl 教练员年度再教育明细
     * @return 结果
     */
    public int updateDtCoachEdudtl(DtCoachEdudtl dtCoachEdudtl);

    /**
     * 批量删除教练员年度再教育明细
     * 
     * @param eduids 需要删除的教练员年度再教育明细主键集合
     * @return 结果
     */
    public int deleteDtCoachEdudtlByEduids(String eduids);

    /**
     * 删除教练员年度再教育明细信息
     * 
     * @param eduid 教练员年度再教育明细主键
     * @return 结果
     */
    public int deleteDtCoachEdudtlByEduid(Long eduid);
}
