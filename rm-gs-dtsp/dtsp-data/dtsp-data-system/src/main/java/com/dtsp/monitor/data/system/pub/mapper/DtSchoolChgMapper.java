package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolChg;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 培训机构信息变更Mapper接口
 *
 * @author sh
 * @date 2024-07-02
 */
@Repository
public interface DtSchoolChgMapper extends BaseMapper<DtSchoolChg>
{
    /**
     * 查询培训机构信息变更
     *
     * @param id 培训机构信息变更主键
     * @return 培训机构信息变更
     */
    public DtSchoolChg selectDtSchoolChgById(Long id);

    /**
     * 查询培训机构信息变更列表
     *
     * @param dtSchoolChg 培训机构信息变更
     * @return 培训机构信息变更集合
     */
    public List<DtSchoolChg> selectDtSchoolChgList(DtSchoolChg dtSchoolChg);

    /**
     * 新增培训机构信息变更
     *
     * @param dtSchoolChg 培训机构信息变更
     * @return 结果
     */
    public int insertDtSchoolChg(DtSchoolChg dtSchoolChg);

    /**
     * 修改培训机构信息变更
     *
     * @param dtSchoolChg 培训机构信息变更
     * @return 结果
     */
    public int updateDtSchoolChg(DtSchoolChg dtSchoolChg);

    /**
     * 删除培训机构信息变更
     *
     * @param id 培训机构信息变更主键
     * @return 结果
     */
    public int deleteDtSchoolChgById(Long id);

    /**
     * 批量删除培训机构信息变更
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtSchoolChgByIds(String[] ids);
}