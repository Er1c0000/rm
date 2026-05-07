package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtCoachEdudtlMapper;
import com.dtsp.monitor.data.system.pub.domain.DtCoachEdudtl;
import com.dtsp.monitor.data.system.pub.service.IDtCoachEdudtlService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 教练员年度再教育明细Service业务层处理
 * 
 * @author sh
 * @date 2024-12-29
 */
@Service
public class DtCoachEdudtlServiceImpl extends ServiceImpl<DtCoachEdudtlMapper, DtCoachEdudtl> implements IDtCoachEdudtlService
{
    @Autowired
    private DtCoachEdudtlMapper dtCoachEdudtlMapper;

    /**
     * 查询教练员年度再教育明细
     * 
     * @param eduid 教练员年度再教育明细主键
     * @return 教练员年度再教育明细
     */
    @Override
    public DtCoachEdudtl selectDtCoachEdudtlByEduid(Long eduid)
    {
        return dtCoachEdudtlMapper.selectDtCoachEdudtlByEduid(eduid);
    }

    /**
     * 查询教练员年度再教育明细列表
     * 
     * @param dtCoachEdudtl 教练员年度再教育明细
     * @return 教练员年度再教育明细
     */
    @Override
    public List<DtCoachEdudtl> selectDtCoachEdudtlList(DtCoachEdudtl dtCoachEdudtl)
    {
        return dtCoachEdudtlMapper.selectDtCoachEdudtlList(dtCoachEdudtl);
    }

    /**
     * 新增教练员年度再教育明细
     * 
     * @param dtCoachEdudtl 教练员年度再教育明细
     * @return 结果
     */
    @Override
    public int insertDtCoachEdudtl(DtCoachEdudtl dtCoachEdudtl)
    {
        return dtCoachEdudtlMapper.insertDtCoachEdudtl(dtCoachEdudtl);
    }

    /**
     * 修改教练员年度再教育明细
     * 
     * @param dtCoachEdudtl 教练员年度再教育明细
     * @return 结果
     */
    @Override
    public int updateDtCoachEdudtl(DtCoachEdudtl dtCoachEdudtl)
    {
        return dtCoachEdudtlMapper.updateDtCoachEdudtl(dtCoachEdudtl);
    }

    /**
     * 批量删除教练员年度再教育明细
     * 
     * @param eduids 需要删除的教练员年度再教育明细主键
     * @return 结果
     */
    @Override
    public int deleteDtCoachEdudtlByEduids(String eduids)
    {
        return dtCoachEdudtlMapper.deleteDtCoachEdudtlByEduids(Convert.toStrArray(eduids));
    }

    /**
     * 删除教练员年度再教育明细信息
     * 
     * @param eduid 教练员年度再教育明细主键
     * @return 结果
     */
    @Override
    public int deleteDtCoachEdudtlByEduid(Long eduid)
    {
        return dtCoachEdudtlMapper.deleteDtCoachEdudtlByEduid(eduid);
    }
}
