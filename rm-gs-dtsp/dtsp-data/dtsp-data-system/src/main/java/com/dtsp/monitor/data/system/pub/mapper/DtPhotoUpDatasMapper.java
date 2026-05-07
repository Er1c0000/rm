package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtPhotoUpDatas;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * tcp图片上传数据包Mapper接口
 * 
 * @author sh
 * @date 2024-07-27
 */
public interface DtPhotoUpDatasMapper extends BaseMapper<DtPhotoUpDatas>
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
     * 删除tcp图片上传数据包
     * 
     * @param id tcp图片上传数据包主键
     * @return 结果
     */
    public int deleteDtPhotoUpDatasById(Long id);

    /**
     * 批量删除tcp图片上传数据包
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtPhotoUpDatasByIds(String[] ids);
}
