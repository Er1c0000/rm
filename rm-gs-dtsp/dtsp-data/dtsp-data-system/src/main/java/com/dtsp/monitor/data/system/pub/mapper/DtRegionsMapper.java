package com.dtsp.monitor.data.system.pub.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.Vo.RegionsDistrictVo;
import com.dtsp.monitor.data.system.pub.domain.DtRegions;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 驾校教学区域Mapper接口
 * 
 * @author sh
 * @date 2024-06-24
 */
@Repository
public interface DtRegionsMapper extends BaseMapper<DtRegions>
{
    /**
     * 查询驾校教学区域
     * 
     * @param id 驾校教学区域主键
     * @return 驾校教学区域
     */
    public DtRegions selectDtRegionsById(Long id);

    /**
     * 查询驾校教学区域列表
     * 
     * @param dtRegions 驾校教学区域
     * @return 驾校教学区域集合
     */
    public List<DtRegions> selectDtRegionsList(DtRegions dtRegions);

    /**
     * 新增驾校教学区域
     * 
     * @param dtRegions 驾校教学区域
     * @return 结果
     */
    public int insertDtRegions(DtRegions dtRegions);

    /**
     * 修改驾校教学区域
     * 
     * @param dtRegions 驾校教学区域
     * @return 结果
     */
    public int updateDtRegions(DtRegions dtRegions);

    /**
     * 删除驾校教学区域
     * 
     * @param id 驾校教学区域主键
     * @return 结果
     */
    public int deleteDtRegionsById(Integer id);

    /**
     * 批量删除驾校教学区域
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtRegionsByIds(String[] ids);


    DtRegions queryBySeq(@Param("inscode") String inscode,@Param("seq") String seq);

    List<RegionsDistrictVo> queryRegionsByDistrict(List<Long> jurids, List<Long> schoolids);

    int calRegionCnt(List<Long> jurids, List<Long> schoolids);

    /**
     * 查询今日审核
     *
     */
    Long queryRegionCheckByDistrict(List<Long> jurids, List<Long> schoolids);

    /**
     * 查询未审核
     *
     */
    Long queryRegionUnCheckByDistrict(List<Long> jurids, List<Long> schoolids);
}
