package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolChgbasedataMapper;
import com.dtsp.monitor.data.system.pub.service.IDtSchoolChgbasedataService;
import org.springframework.beans.factory.annotation.Autowired;
import com.dtsp.monitor.base.common.core.text.Convert;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DtSchoolChgbasedataServiceImpl extends ServiceImpl<DtSchoolChgbasedataMapper, DtSchoolChgbasedata> implements IDtSchoolChgbasedataService
{
    @Autowired
    private DtSchoolChgbasedataMapper dtSchoolChgbasedataMapper;

    /**
     * 查询驾校相关基础数据变更
     *
     * @param id 驾校相关基础数据变更主键
     * @return 驾校相关基础数据变更
     */
    @Override
    public DtSchoolChgbasedata selectDtSchoolChgbasedataById(Long id)
    {
        return dtSchoolChgbasedataMapper.selectDtSchoolChgbasedataById(id);
    }

    /**
     * 查询驾校相关基础数据变更列表
     *
     * @param dtSchoolChgbasedata 驾校相关基础数据变更
     * @return 驾校相关基础数据变更
     */
    @Override
    public List<DtSchoolChgbasedata> selectDtSchoolChgbasedataList(DtSchoolChgbasedata dtSchoolChgbasedata)
    {
        return dtSchoolChgbasedataMapper.selectDtSchoolChgbasedataList(dtSchoolChgbasedata);
    }

    /**
     * 新增驾校相关基础数据变更
     *
     * @param dtSchoolChgbasedata 驾校相关基础数据变更
     * @return 结果
     */
    @Override
    public int insertDtSchoolChgbasedata(DtSchoolChgbasedata dtSchoolChgbasedata)
    {
        return dtSchoolChgbasedataMapper.insertDtSchoolChgbasedata(dtSchoolChgbasedata);
    }

    /**
     * 修改驾校相关基础数据变更
     *
     * @param dtSchoolChgbasedata 驾校相关基础数据变更
     * @return 结果
     */
    @Override
    public int updateDtSchoolChgbasedata(DtSchoolChgbasedata dtSchoolChgbasedata)
    {
        return dtSchoolChgbasedataMapper.updateDtSchoolChgbasedata(dtSchoolChgbasedata);
    }

    /**
     * 批量删除驾校相关基础数据变更
     *
     * @param ids 需要删除的驾校相关基础数据变更主键
     * @return 结果
     */
    @Override
    public int deleteDtSchoolChgbasedataByIds(String ids)
    {
        return dtSchoolChgbasedataMapper.deleteDtSchoolChgbasedataByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除驾校相关基础数据变更信息
     *
     * @param id 驾校相关基础数据变更主键
     * @return 结果
     */
    @Override
    public int deleteDtSchoolChgbasedataById(Long id)
    {
        return dtSchoolChgbasedataMapper.deleteDtSchoolChgbasedataById(id);
    }
}
