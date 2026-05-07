package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtPhotoUpDatas;

import java.util.List;

/**
 * tcp图片上传数据包Service接口
 * 
 * @author sh
 * @date 2024-07-27
 */
public interface IDtPhotoUpDatasService extends IService<DtPhotoUpDatas>
{
    /**
     * 查询tcp图片上传数据包
     * 
     * @param id tcp图片上传数据包主键
     * @return tcp图片上传数据包
     */
    public DtPhotoUpDatas selectDtPhotoUpDatasById(Long id);

    /**
     * 查询tcp图片上传数据包列表
     * 
     * @param dtPhotoUpDatas tcp图片上传数据包
     * @return tcp图片上传数据包集合
     */
    public List<DtPhotoUpDatas> selectDtPhotoUpDatasList(DtPhotoUpDatas dtPhotoUpDatas);

    /**
     * 新增tcp图片上传数据包
     * 
     * @param dtPhotoUpDatas tcp图片上传数据包
     * @return 结果
     */
    public int insertDtPhotoUpDatas(DtPhotoUpDatas dtPhotoUpDatas);

    /**
     * 修改tcp图片上传数据包
     * 
     * @param dtPhotoUpDatas tcp图片上传数据包
     * @return 结果
     */
    public int updateDtPhotoUpDatas(DtPhotoUpDatas dtPhotoUpDatas);

    /**
     * 批量删除tcp图片上传数据包
     * 
     * @param ids 需要删除的tcp图片上传数据包主键集合
     * @return 结果
     */
    public int deleteDtPhotoUpDatasByIds(String ids);

    /**
     * 删除tcp图片上传数据包信息
     * 
     * @param id tcp图片上传数据包主键
     * @return 结果
     */
    public int deleteDtPhotoUpDatasById(Long id);
}
