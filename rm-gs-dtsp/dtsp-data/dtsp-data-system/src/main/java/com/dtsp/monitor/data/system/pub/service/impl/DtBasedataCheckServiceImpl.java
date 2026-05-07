package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtBasedataCheck;
import com.dtsp.monitor.data.system.pub.mapper.DtBasedataCheckMapper;
import com.dtsp.monitor.data.system.pub.service.IDtBasedataCheckService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 驾校基础信息审核Service业务层处理
 * 
 * @author sh
 * @date 2024-07-09
 */
@Service
public class DtBasedataCheckServiceImpl extends ServiceImpl<DtBasedataCheckMapper, DtBasedataCheck> implements IDtBasedataCheckService
{
    @Autowired
    private DtBasedataCheckMapper dtBasedataCheckMapper;

    /**
     * 查询驾校基础信息审核
     * 
     * @param id 驾校基础信息审核主键
     * @return 驾校基础信息审核
     */
    @Override
    public DtBasedataCheck selectDtBasedataCheckById(Long id)
    {
        return dtBasedataCheckMapper.selectDtBasedataCheckById(id);
    }

    /**
     * 查询驾校基础信息审核列表
     * 
     * @param dtBasedataCheck 驾校基础信息审核
     * @return 驾校基础信息审核
     */
    @Override
    public List<DtBasedataCheck> selectDtBasedataCheckList(DtBasedataCheck dtBasedataCheck)
    {
        return dtBasedataCheckMapper.selectDtBasedataCheckList(dtBasedataCheck);
    }

    /**
     * 新增驾校基础信息审核
     * 
     * @param dtBasedataCheck 驾校基础信息审核
     * @return 结果
     */
    @Override
    public int insertDtBasedataCheck(DtBasedataCheck dtBasedataCheck)
    {
        return dtBasedataCheckMapper.insertDtBasedataCheck(dtBasedataCheck);
    }

    /**
     * 修改驾校基础信息审核
     * 
     * @param dtBasedataCheck 驾校基础信息审核
     * @return 结果
     */
    @Override
    public int updateDtBasedataCheck(DtBasedataCheck dtBasedataCheck)
    {
        return dtBasedataCheckMapper.updateDtBasedataCheck(dtBasedataCheck);
    }

    /**
     * 批量删除驾校基础信息审核
     * 
     * @param ids 需要删除的驾校基础信息审核主键
     * @return 结果
     */
    @Override
    public int deleteDtBasedataCheckByIds(String ids)
    {
        return dtBasedataCheckMapper.deleteDtBasedataCheckByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除驾校基础信息审核信息
     * 
     * @param id 驾校基础信息审核主键
     * @return 结果
     */
    @Override
    public int deleteDtBasedataCheckById(Long id)
    {
        return dtBasedataCheckMapper.deleteDtBasedataCheckById(id);
    }
}
