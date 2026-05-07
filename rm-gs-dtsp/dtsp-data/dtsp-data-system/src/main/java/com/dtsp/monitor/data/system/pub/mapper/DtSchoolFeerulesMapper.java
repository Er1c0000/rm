package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtSchoolFeerules;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 培训机构信息变更Mapper接口
 *
 * @author sh
 * @date 2024-07-09
 */
@Repository
public interface DtSchoolFeerulesMapper extends BaseMapper<DtSchoolFeerules> {
    /**
     * 查询驾校培训收费标准
     *
     * @param id 驾校培训收费标准主键
     * @return 驾校培训收费标准
     */
    public DtSchoolFeerules selectDtSchoolFeerulesById(Long id);

    /**
     * 查询驾校培训收费标准列表
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 驾校培训收费标准集合
     */
    public List<DtSchoolFeerules> selectDtSchoolFeerulesList(DtSchoolFeerules dtSchoolFeerules);

    /**
     * 新增驾校培训收费标准
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 结果
     */
    public int insertDtSchoolFeerules(DtSchoolFeerules dtSchoolFeerules);

    /**
     * 修改驾校培训收费标准
     *
     * @param dtSchoolFeerules 驾校培训收费标准
     * @return 结果
     */
    public int updateDtSchoolFeerules(DtSchoolFeerules dtSchoolFeerules);

    /**
     * 删除驾校培训收费标准
     *
     * @param id 驾校培训收费标准主键
     * @return 结果
     */
    public int deleteDtSchoolFeerulesById(Long id);

    /**
     * 批量删除驾校培训收费标准
     *
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtSchoolFeerulesByIds(String[] ids);

    DtSchoolFeerules queryBySeq(@Param("inscode") String inscode, @Param("seq") String seq);
}
