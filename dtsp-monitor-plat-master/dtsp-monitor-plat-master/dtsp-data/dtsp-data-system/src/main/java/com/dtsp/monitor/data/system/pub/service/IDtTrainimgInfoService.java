package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.domain.DtTrainimgInfo;

import java.util.List;

public interface IDtTrainimgInfoService extends IService<DtTrainimgInfo>
{
    /**
     * 查询培训过程图片资料
     *
     * @param id 培训过程图片资料主键
     * @return 培训过程图片资料
     */
    public DtTrainimgInfo selectDtTrainimgInfoById(Long id);

    /**
     * 查询培训过程图片资料列表
     *
     * @param dtTrainimgInfo 培训过程图片资料
     * @return 培训过程图片资料集合
     */
    public List<DtTrainimgInfo> selectDtTrainimgInfoList(DtTrainimgInfo dtTrainimgInfo);

    /**
     * 新增培训过程图片资料
     *
     * @param dtTrainimgInfo 培训过程图片资料
     * @return 结果
     */
    public int insertDtTrainimgInfo(DtTrainimgInfo dtTrainimgInfo);

    /**
     * 修改培训过程图片资料
     *
     * @param dtTrainimgInfo 培训过程图片资料
     * @return 结果
     */
    public int updateDtTrainimgInfo(DtTrainimgInfo dtTrainimgInfo);

    /**
     * 批量删除培训过程图片资料
     *
     * @param ids 需要删除的培训过程图片资料主键集合
     * @return 结果
     */
    public int deleteDtTrainimgInfoByIds(String ids);

    /**
     * 删除培训过程图片资料信息
     *
     * @param id 培训过程图片资料主键
     * @return 结果
     */
    public int deleteDtTrainimgInfoById(Long id);
}
