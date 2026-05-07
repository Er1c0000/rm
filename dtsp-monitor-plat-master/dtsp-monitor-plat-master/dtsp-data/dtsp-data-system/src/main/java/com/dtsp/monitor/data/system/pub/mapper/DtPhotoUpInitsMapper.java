package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtPhotoUpInits;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
 * tcp图片上传初始化数据Mapper接口
 * 
 * @author sh
 * @date 2024-07-27
 */
public interface DtPhotoUpInitsMapper extends BaseMapper<DtPhotoUpInits>
{
    /**
     * 查询tcp图片上传初始化数据
     * 
     * @param id tcp图片上传初始化数据主键
     * @return tcp图片上传初始化数据
     */
    public DtPhotoUpInits selectDtPhotoUpInitsById(Long id);

    /**
     * 查询tcp图片上传初始化数据列表
     * 
     * @param dtPhotoUpInits tcp图片上传初始化数据
     * @return tcp图片上传初始化数据集合
     */
    public List<DtPhotoUpInits> selectDtPhotoUpInitsList(DtPhotoUpInits dtPhotoUpInits);

    /**
     * 新增tcp图片上传初始化数据
     * 
     * @param dtPhotoUpInits tcp图片上传初始化数据
     * @return 结果
     */
    public int insertDtPhotoUpInits(DtPhotoUpInits dtPhotoUpInits);

    /**
     * 修改tcp图片上传初始化数据
     * 
     * @param dtPhotoUpInits tcp图片上传初始化数据
     * @return 结果
     */
    public int updateDtPhotoUpInits(DtPhotoUpInits dtPhotoUpInits);

    /**
     * 删除tcp图片上传初始化数据
     * 
     * @param id tcp图片上传初始化数据主键
     * @return 结果
     */
    public int deleteDtPhotoUpInitsById(Long id);

    /**
     * 批量删除tcp图片上传初始化数据
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtPhotoUpInitsByIds(String[] ids);
}
