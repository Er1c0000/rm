package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.domain.DtRegions;

import java.util.List;

/**
 * 驾校教学区域Service接口
 *
 * @author sh
 * @date 2024-06-24
 */
public interface IDtRegionsService extends IService<DtRegions> {
    /**
     * 查询驾校教学区域
     *
     * @param id 驾校教学区域主键
     * @return 驾校教学区域
     */
    DtRegions selectDtRegionsById(Long id);

    /**
     * 查询驾校教学区域列表
     *
     * @param dtRegions 驾校教学区域
     * @return 驾校教学区域集合
     */
    List<DtRegions> selectDtRegionsList(DtRegions dtRegions);

    /**
     * 新增驾校教学区域
     *
     * @param dtRegions 驾校教学区域
     * @return 结果
     */
    int insertDtRegions(DtRegions dtRegions);

    /**
     * 修改驾校教学区域
     *
     * @param dtRegions 驾校教学区域
     * @return 结果
     */
    int updateDtRegions(DtRegions dtRegions);

    /**
     * 批量删除驾校教学区域
     *
     * @param ids 需要删除的驾校教学区域主键集合
     * @return 结果
     */
    int deleteDtRegionsByIds(String ids);

    /**
     * 删除驾校教学区域信息
     *
     * @param id 驾校教学区域主键
     * @return 结果
     */
    int deleteDtRegionsById(Integer id);

    DtRegions queryBySeq(String inscode, String seq);

    List<RealCntVo> calRegionCntByDistrict();

    int calRegionCnt(List<Long> jurids, List<Long> schoolids);

    int editmap(DtRegions dtRegions);

    /**
     * 统计待审核/今日审核数据
     *
     * @return 结果
     */
    CheckTotalVo checkTotalByDistrict();
}
