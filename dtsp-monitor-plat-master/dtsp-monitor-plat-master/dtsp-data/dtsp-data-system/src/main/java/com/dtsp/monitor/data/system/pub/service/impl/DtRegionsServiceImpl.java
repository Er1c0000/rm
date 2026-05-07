package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.Vo.CheckTotalVo;
import com.dtsp.monitor.data.system.pub.Vo.RealCntVo;
import com.dtsp.monitor.data.system.pub.Vo.RegionsDistrictVo;
import com.dtsp.monitor.data.system.pub.domain.DtRegions;
import com.dtsp.monitor.data.system.pub.mapper.DtJurisdictionMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtRegionsMapper;
import com.dtsp.monitor.data.system.pub.mapper.DtSchoolMapper;
import com.dtsp.monitor.data.system.pub.service.IDtRegionsService;
import org.apache.commons.collections.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * 驾校教学区域Service业务层处理
 *
 * @author sh
 * @date 2024-06-24
 */
@Service
public class DtRegionsServiceImpl extends ServiceImpl<DtRegionsMapper, DtRegions> implements IDtRegionsService {
    @Autowired
    private DtRegionsMapper dtRegionsMapper;
    @Autowired
    private DtJurisdictionMapper dtJurisdictionMapper;
    @Autowired
    private DtSchoolMapper dtSchoolMapper;

    /**
     * 查询驾校教学区域
     *
     * @param id 驾校教学区域主键
     * @return 驾校教学区域
     */
    @Override
    public DtRegions selectDtRegionsById(Long id) {
        return dtRegionsMapper.selectDtRegionsById(id);
    }

    /**
     * 查询驾校教学区域列表
     *
     * @param dtRegions 驾校教学区域
     * @return 驾校教学区域
     */
    @Override
    public List<DtRegions> selectDtRegionsList(DtRegions dtRegions) {
        List<DtRegions> list = dtRegionsMapper.selectDtRegionsList(dtRegions);
        return list;
    }

    /**
     * 新增驾校教学区域
     *
     * @param dtRegions 驾校教学区域
     * @return 结果
     */
    @Override
    public int insertDtRegions(DtRegions dtRegions) {
        return dtRegionsMapper.insertDtRegions(dtRegions);
    }

    /**
     * 修改驾校教学区域
     *
     * @param dtRegions 驾校教学区域
     * @return 结果
     */
    @Override
    public int updateDtRegions(DtRegions dtRegions) {
        return dtRegionsMapper.updateDtRegions(dtRegions);
    }

    /**
     * 批量删除驾校教学区域
     *
     * @param ids 需要删除的驾校教学区域主键
     * @return 结果
     */
    @Override
    public int deleteDtRegionsByIds(String ids) {
        return dtRegionsMapper.deleteDtRegionsByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除驾校教学区域信息
     *
     * @param id 驾校教学区域主键
     * @return 结果
     */
    @Override
    public int deleteDtRegionsById(Integer id) {
        return dtRegionsMapper.deleteDtRegionsById(id);
    }

    @Override
    public DtRegions queryBySeq(String inscode, String seq) {
        return dtRegionsMapper.queryBySeq(inscode, seq);
    }

    @Override
    public List<RealCntVo> calRegionCntByDistrict() {
        List<RealCntVo> realCntList = new ArrayList<>();
        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }

        List<RegionsDistrictVo> list = dtRegionsMapper.queryRegionsByDistrict(jurids,schoolids);
        if (CollectionUtils.isNotEmpty(list)) {
            Map<String, List<RegionsDistrictVo>> map = list.stream().filter(
                    s -> StringUtils.isNotEmpty(s.getDistrictName()))
                    .collect(Collectors.groupingBy(RegionsDistrictVo::getDistrictName));
            RealCntVo realCntVo = null;
            for (Map.Entry<String, List<RegionsDistrictVo>> entry : map.entrySet()) {
                realCntVo = new RealCntVo();
                List<RegionsDistrictVo> vos = map.get(entry.getKey());
                realCntVo.setDistrictName(entry.getKey());
                if (CollectionUtils.isNotEmpty(vos)) {
                    realCntVo.setCnt(vos.size());
                } else {
                    realCntVo.setCnt(0);
                }
                realCntList.add(realCntVo);
            }
        }
        return realCntList;
    }

    @Override
    public int calRegionCnt(List<Long> jurids, List<Long> schoolids) {
        return dtRegionsMapper.calRegionCnt(jurids,schoolids);
    }

    @Override
    public int editmap(DtRegions dtRegions) {
        DtRegions regions = new DtRegions();
        regions.setId(dtRegions.getId());
        regions.setPolygon(dtRegions.getPolygon());
        /*if(StringUtils.isNotEmpty(dtRegions.getRegions())) {
            JSONArray maps = JSONUtil.parseArray(dtRegions.getRegions());
            regions.setPolygon(maps.get(0).toString());
        }*/
        return dtRegionsMapper.updateDtRegions(regions);
    }

    @Override
    public CheckTotalVo checkTotalByDistrict() {
        List<Long> jurids = new ArrayList<>();
        List<Long> schoolids = new ArrayList<>();
        if(!ShiroUtils.getSysUser().isAdmin()){
            jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());
        }
        if(!ShiroUtils.getSysUser().isAdmin()){
            schoolids = dtSchoolMapper.selectSchoolidsByUserid(ShiroUtils.getSysUser().getUserId());
        }

        Long regionCheck = dtRegionsMapper.queryRegionCheckByDistrict(jurids,schoolids);
        Long regionUnCheck = dtRegionsMapper.queryRegionUnCheckByDistrict(jurids,schoolids);
        CheckTotalVo vo = new CheckTotalVo();
        vo.setRegionsCheck(regionCheck);
        vo.setRegionsUnCheck(regionUnCheck);
        return vo;
    }
}
