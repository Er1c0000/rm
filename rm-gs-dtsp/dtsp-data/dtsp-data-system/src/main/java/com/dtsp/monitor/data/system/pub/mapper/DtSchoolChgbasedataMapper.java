package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChgbasedata;
import org.springframework.stereotype.Repository;

/**
 * 驾校相关基础数据变更Mapper接口
 *
 * @author sh
 * @date 2024-07-02
 */
@Repository
public interface DtSchoolChgbasedataMapper extends BaseMapper<DtSchoolChgbasedata>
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
     * 删除驾校相关基础数据变更
     *
     * @param id 驾校相关基础数据变更主键
     * @return 结果
     */
    public int deleteDtSchoolChgbasedataById(Long id);

    /**
     * 批量删除驾校相关基础数据变更
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtSchoolChgbasedataByIds(String[] ids);
}
