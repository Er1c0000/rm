package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChg;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolChgMapper;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.dtsp.monitor.base.common.core.text.Convert;

import java.util.List;

/**
 * 培训机构信息变更Service业务层处理
 *
 * @author sh
 * @date 2024-07-02
 */
@Service
public class DtSchoolChgServiceImpl extends ServiceImpl<DtSchoolChgMapper, DtSchoolChg> implements IDtSchoolChgService
{
    @Autowired
    private DtSchoolChgMapper dtSchoolChgMapper;

    /**
     * 查询培训机构信息变更
     *
     * @param id 培训机构信息变更主键
     * @return 培训机构信息变更
     */
    @Override
    public DtSchoolChg selectDtSchoolChgById(Long id)
    {
        return dtSchoolChgMapper.selectDtSchoolChgById(id);
    }

    /**
     * 查询培训机构信息变更列表
     *
     * @param dtSchoolChg 培训机构信息变更
     * @return 培训机构信息变更
     */
    @Override
    public List<DtSchoolChg> selectDtSchoolChgList(DtSchoolChg dtSchoolChg)
    {
        return dtSchoolChgMapper.selectDtSchoolChgList(dtSchoolChg);
    }

    /**
     * 新增培训机构信息变更
     *
     * @param dtSchoolChg 培训机构信息变更
     * @return 结果
     */
    @Override
    public int insertDtSchoolChg(DtSchoolChg dtSchoolChg)
    {
        return dtSchoolChgMapper.insertDtSchoolChg(dtSchoolChg);
    }

    /**
     * 修改培训机构信息变更
     *
     * @param dtSchoolChg 培训机构信息变更
     * @return 结果
     */
    @Override
    public int updateDtSchoolChg(DtSchoolChg dtSchoolChg)
    {
        return dtSchoolChgMapper.updateDtSchoolChg(dtSchoolChg);
    }

    /**
     * 批量删除培训机构信息变更
     *
     * @param ids 需要删除的培训机构信息变更主键
     * @return 结果
     */
    @Override
    public int deleteDtSchoolChgByIds(String ids)
    {
        return dtSchoolChgMapper.deleteDtSchoolChgByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除培训机构信息变更信息
     *
     * @param id 培训机构信息变更主键
     * @return 结果
     */
    @Override
    public int deleteDtSchoolChgById(Long id)
    {
        return dtSchoolChgMapper.deleteDtSchoolChgById(id);
    }
}
