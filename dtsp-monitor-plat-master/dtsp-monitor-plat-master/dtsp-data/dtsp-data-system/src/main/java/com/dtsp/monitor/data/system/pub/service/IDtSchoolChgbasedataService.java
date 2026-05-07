package com.dtsp.monitor.data.system.pub.service;

import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

public interface IDtSchoolChgbasedataService extends IService<DtSchoolChgbasedata>
{
    /**
     * 查询驾校相关基础数据变更
     *
     * @param id 驾校相关基础数据变更主键
     * @return 驾校相关基础数据变更
     */
    public DtSchoolChgbasedata selectDtSchoolChgbasedataById(Long id);

    /**
     * 查询驾校相关基础数据变更列表
     *
     * @param dtSchoolChgbasedata 驾校相关基础数据变更
     * @return 驾校相关基础数据变更集合
     */
    public List<DtSchoolChgbasedata> selectDtSchoolChgbasedataList(DtSchoolChgbasedata dtSchoolChgbasedata);

    /**
     * 新增驾校相关基础数据变更
     *
     * @param dtSchoolChgbasedata 驾校相关基础数据变更
     * @return 结果
     */
    public int insertDtSchoolChgbasedata(DtSchoolChgbasedata dtSchoolChgbasedata);

    /**
     * 修改驾校相关基础数据变更
     *
     * @param dtSchoolChgbasedata 驾校相关基础数据变更
     * @return 结果
     */
    public int updateDtSchoolChgbasedata(DtSchoolChgbasedata dtSchoolChgbasedata);

    /**
     * 批量删除驾校相关基础数据变更
     *
     * @param ids 需要删除的驾校相关基础数据变更主键集合
     * @return 结果
     */
    public int deleteDtSchoolChgbasedataByIds(String ids);

    /**
     * 删除驾校相关基础数据变更信息
     *
     * @param id 驾校相关基础数据变更主键
     * @return 结果
     */
    public int deleteDtSchoolChgbasedataById(Long id);
}