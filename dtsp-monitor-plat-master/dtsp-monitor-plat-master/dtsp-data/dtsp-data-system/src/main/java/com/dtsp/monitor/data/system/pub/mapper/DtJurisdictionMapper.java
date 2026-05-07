package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdiction;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Param;

/**
 * 管辖机构，本手工维护Mapper接口
 * 
 * @author sh
 * @date 2024-07-29
 */
public interface DtJurisdictionMapper extends BaseMapper<DtJurisdiction>
{
    /**
     * 查询管辖机构，本手工维护
     * 
     * @param jurid 管辖机构，本手工维护主键
     * @return 管辖机构，本手工维护
     */
    public DtJurisdiction selectDtJurisdictionByJurid(Long jurid);

    /**
     * 查询管辖机构，本手工维护列表
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 管辖机构，本手工维护集合
     */
    public List<DtJurisdiction> selectDtJurisdictionList(DtJurisdiction dtJurisdiction);

    /**
     * 新增管辖机构，本手工维护
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 结果
     */
    public int insertDtJurisdiction(DtJurisdiction dtJurisdiction);

    /**
     * 修改管辖机构，本手工维护
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 结果
     */
    public int updateDtJurisdiction(DtJurisdiction dtJurisdiction);

    /**
     * 删除管辖机构，本手工维护
     * 
     * @param jurid 管辖机构，本手工维护主键
     * @return 结果
     */
    public int deleteDtJurisdictionByJurid(Long jurid);

    /**
     * 批量删除管辖机构，本手工维护
     * 
     * @param jurids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtJurisdictionByJurids(String[] jurids);

    void init(@Param(value = "jurid")Long jurid);

    List<DtJurisdiction> selectChiledcodeList(@Param(value = "jurid")Long jurid);

    List<Long> selectJuridsByUserid(@Param(value = "userId")Long userId);
}
