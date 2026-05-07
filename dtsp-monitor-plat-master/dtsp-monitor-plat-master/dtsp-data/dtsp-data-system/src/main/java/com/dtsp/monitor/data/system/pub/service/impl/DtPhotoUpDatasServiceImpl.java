package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtPhotoUpDatasMapper;
import com.dtsp.monitor.data.system.pub.domain.DtPhotoUpDatas;
import com.dtsp.monitor.data.system.pub.service.IDtPhotoUpDatasService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * tcp图片上传数据包Service业务层处理
 * 
 * @author sh
 * @date 2024-07-27
 */
@Service
public class DtPhotoUpDatasServiceImpl extends ServiceImpl<DtPhotoUpDatasMapper, DtPhotoUpDatas> implements IDtPhotoUpDatasService
{
    @Autowired
    private DtPhotoUpDatasMapper dtPhotoUpDatasMapper;

    /**
     * 查询tcp图片上传数据包
     * 
     * @param id tcp图片上传数据包主键
     * @return tcp图片上传数据包
     */
    @Override
    public DtPhotoUpDatas selectDtPhotoUpDatasById(Long id)
    {
        return dtPhotoUpDatasMapper.selectDtPhotoUpDatasById(id);
    }

    /**
     * 查询tcp图片上传数据包列表
     * 
     * @param dtPhotoUpDatas tcp图片上传数据包
     * @return tcp图片上传数据包
     */
    @Override
    public List<DtPhotoUpDatas> selectDtPhotoUpDatasList(DtPhotoUpDatas dtPhotoUpDatas)
    {
        return dtPhotoUpDatasMapper.selectDtPhotoUpDatasList(dtPhotoUpDatas);
    }

    /**
     * 新增tcp图片上传数据包
     * 
     * @param dtPhotoUpDatas tcp图片上传数据包
     * @return 结果
     */
    @Override
    public int insertDtPhotoUpDatas(DtPhotoUpDatas dtPhotoUpDatas)
    {
        return dtPhotoUpDatasMapper.insertDtPhotoUpDatas(dtPhotoUpDatas);
    }

    /**
     * 修改tcp图片上传数据包
     * 
     * @param dtPhotoUpDatas tcp图片上传数据包
     * @return 结果
     */
    @Override
    public int updateDtPhotoUpDatas(DtPhotoUpDatas dtPhotoUpDatas)
    {
        return dtPhotoUpDatasMapper.updateDtPhotoUpDatas(dtPhotoUpDatas);
    }

    /**
     * 批量删除tcp图片上传数据包
     * 
     * @param ids 需要删除的tcp图片上传数据包主键
     * @return 结果
     */
    @Override
    public int deleteDtPhotoUpDatasByIds(String ids)
    {
        return dtPhotoUpDatasMapper.deleteDtPhotoUpDatasByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除tcp图片上传数据包信息
     * 
     * @param id tcp图片上传数据包主键
     * @return 结果
     */
    @Override
    public int deleteDtPhotoUpDatasById(Long id)
    {
        return dtPhotoUpDatasMapper.deleteDtPhotoUpDatasById(id);
    }
}
