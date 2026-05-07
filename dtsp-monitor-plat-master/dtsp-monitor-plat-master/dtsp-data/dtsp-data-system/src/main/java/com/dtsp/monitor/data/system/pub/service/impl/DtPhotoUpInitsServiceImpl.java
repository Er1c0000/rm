package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtPhotoUpInitsMapper;
import com.dtsp.monitor.data.system.pub.domain.DtPhotoUpInits;
import com.dtsp.monitor.data.system.pub.service.IDtPhotoUpInitsService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * tcp图片上传初始化数据Service业务层处理
 * 
 * @author sh
 * @date 2024-07-27
 */
@Service
public class DtPhotoUpInitsServiceImpl extends ServiceImpl<DtPhotoUpInitsMapper, DtPhotoUpInits> implements IDtPhotoUpInitsService
{
    @Autowired
    private DtPhotoUpInitsMapper dtPhotoUpInitsMapper;

    /**
     * 查询tcp图片上传初始化数据
     * 
     * @param id tcp图片上传初始化数据主键
     * @return tcp图片上传初始化数据
     */
    @Override
    public DtPhotoUpInits selectDtPhotoUpInitsById(Long id)
    {
        return dtPhotoUpInitsMapper.selectDtPhotoUpInitsById(id);
    }

    /**
     * 查询tcp图片上传初始化数据列表
     * 
     * @param dtPhotoUpInits tcp图片上传初始化数据
     * @return tcp图片上传初始化数据
     */
    @Override
    public List<DtPhotoUpInits> selectDtPhotoUpInitsList(DtPhotoUpInits dtPhotoUpInits)
    {
        return dtPhotoUpInitsMapper.selectDtPhotoUpInitsList(dtPhotoUpInits);
    }

    /**
     * 新增tcp图片上传初始化数据
     * 
     * @param dtPhotoUpInits tcp图片上传初始化数据
     * @return 结果
     */
    @Override
    public int insertDtPhotoUpInits(DtPhotoUpInits dtPhotoUpInits)
    {
        return dtPhotoUpInitsMapper.insertDtPhotoUpInits(dtPhotoUpInits);
    }

    /**
     * 修改tcp图片上传初始化数据
     * 
     * @param dtPhotoUpInits tcp图片上传初始化数据
     * @return 结果
     */
    @Override
    public int updateDtPhotoUpInits(DtPhotoUpInits dtPhotoUpInits)
    {
        return dtPhotoUpInitsMapper.updateDtPhotoUpInits(dtPhotoUpInits);
    }

    /**
     * 批量删除tcp图片上传初始化数据
     * 
     * @param ids 需要删除的tcp图片上传初始化数据主键
     * @return 结果
     */
    @Override
    public int deleteDtPhotoUpInitsByIds(String ids)
    {
        return dtPhotoUpInitsMapper.deleteDtPhotoUpInitsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tcp图片上传初始化数据信息
     * 
     * @param id tcp图片上传初始化数据主键
     * @return 结果
     */
    @Override
    public int deleteDtPhotoUpInitsById(Long id)
    {
        return dtPhotoUpInitsMapper.deleteDtPhotoUpInitsById(id);
    }
}
