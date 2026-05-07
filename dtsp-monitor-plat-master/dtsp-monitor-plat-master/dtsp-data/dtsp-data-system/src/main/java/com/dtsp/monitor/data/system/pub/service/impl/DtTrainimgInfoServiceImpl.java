package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtTrainimgInfo;
import com.dtsp.monitor.data.system.pub.mapper.DtTrainimgInfoMapper;
import com.dtsp.monitor.data.system.pub.service.IDtTrainimgInfoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DtTrainimgInfoServiceImpl extends ServiceImpl<DtTrainimgInfoMapper, DtTrainimgInfo> implements IDtTrainimgInfoService
{
    @Autowired
    private DtTrainimgInfoMapper dtTrainimgInfoMapper;

    /**
     * 查询培训过程图片资料
     *
     * @param id 培训过程图片资料主键
     * @return 培训过程图片资料
     */
    @Override
    public DtTrainimgInfo selectDtTrainimgInfoById(Long id)
    {
        return dtTrainimgInfoMapper.selectDtTrainimgInfoById(id);
    }

    /**
     * 查询培训过程图片资料列表
     *
     * @param dtTrainimgInfo 培训过程图片资料
     * @return 培训过程图片资料
     */
    @Override
    public List<DtTrainimgInfo> selectDtTrainimgInfoList(DtTrainimgInfo dtTrainimgInfo)
    {
        return dtTrainimgInfoMapper.selectDtTrainimgInfoList(dtTrainimgInfo);
    }

    /**
     * 新增培训过程图片资料
     *
     * @param dtTrainimgInfo 培训过程图片资料
     * @return 结果
     */
    @Override
    public int insertDtTrainimgInfo(DtTrainimgInfo dtTrainimgInfo)
    {
        return dtTrainimgInfoMapper.insertDtTrainimgInfo(dtTrainimgInfo);
    }

    /**
     * 修改培训过程图片资料
     *
     * @param dtTrainimgInfo 培训过程图片资料
     * @return 结果
     */
    @Override
    public int updateDtTrainimgInfo(DtTrainimgInfo dtTrainimgInfo)
    {
        return dtTrainimgInfoMapper.updateDtTrainimgInfo(dtTrainimgInfo);
    }

    /**
     * 批量删除培训过程图片资料
     *
     * @param ids 需要删除的培训过程图片资料主键
     * @return 结果
     */
    @Override
    public int deleteDtTrainimgInfoByIds(String ids)
    {
        return dtTrainimgInfoMapper.deleteDtTrainimgInfoByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除培训过程图片资料信息
     *
     * @param id 培训过程图片资料主键
     * @return 结果
     */
    @Override
    public int deleteDtTrainimgInfoById(Long id)
    {
        return dtTrainimgInfoMapper.deleteDtTrainimgInfoById(id);
    }
}
