package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import java.util.stream.Collectors;

import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONUtil;
import com.dtsp.monitor.base.common.core.domain.Ztree;
import com.dtsp.monitor.base.common.utils.ShiroUtils;
import com.dtsp.monitor.base.common.utils.StringUtils;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdictionRegion;
import com.dtsp.monitor.data.system.pub.mapper.DtJurisdictionRegionMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.data.system.pub.mapper.DtJurisdictionMapper;
import com.dtsp.monitor.data.system.pub.domain.DtJurisdiction;
import com.dtsp.monitor.data.system.pub.service.IDtJurisdictionService;
import com.dtsp.monitor.base.common.core.text.Convert;
import org.springframework.transaction.annotation.Transactional;

/**
 * 管辖机构，本手工维护Service业务层处理
 * 
 * @author sh
 * @date 2024-07-29
 */
@Service
public class DtJurisdictionServiceImpl extends ServiceImpl<DtJurisdictionMapper, DtJurisdiction> implements IDtJurisdictionService
{
    @Autowired
    private DtJurisdictionMapper dtJurisdictionMapper;
    @Autowired
    private DtJurisdictionRegionMapper dtJurisdictionRegionMapper;
    /**
     * 查询管辖机构，本手工维护
     * 
     * @param jurid 管辖机构，本手工维护主键
     * @return 管辖机构，本手工维护
     */
    @Override
    public DtJurisdiction selectDtJurisdictionByJurid(Long jurid)
    {
        return dtJurisdictionMapper.selectDtJurisdictionByJurid(jurid);
    }

    /**
     * 查询管辖机构，本手工维护列表
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 管辖机构，本手工维护
     */
    @Override
    public List<DtJurisdiction> selectDtJurisdictionList(DtJurisdiction dtJurisdiction)
    {
        return dtJurisdictionMapper.selectDtJurisdictionList(dtJurisdiction);
    }

    /**
     * 新增管辖机构，本手工维护
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 结果
     */
    @Override
    @Transactional
    public int insertDtJurisdiction(DtJurisdiction dtJurisdiction)
    {
        int num = dtJurisdictionMapper.insertDtJurisdiction(dtJurisdiction);
        if(StringUtils.isNotEmpty(dtJurisdiction.getRegions())){
            JSONArray regions = JSONUtil.parseArray(dtJurisdiction.getRegions());
            for (int i = 0; i < regions.size(); i++) {
                DtJurisdictionRegion region = new DtJurisdictionRegion();
                region.setJuridId(dtJurisdiction.getJurid());
                region.setCoordinates(regions.get(i).toString());
                dtJurisdictionRegionMapper.insertDtJurisdictionRegion(region);
            }
        }
        return num;
    }

    /**
     * 修改管辖机构，本手工维护
     * 
     * @param dtJurisdiction 管辖机构，本手工维护
     * @return 结果
     */
    @Override
    @Transactional
    public int updateDtJurisdiction(DtJurisdiction dtJurisdiction)
    {
        dtJurisdictionRegionMapper.deleteRegionByJuridId(dtJurisdiction.getJurid());
        //System.out.println(dtJurisdiction.getRegions());
        if(StringUtils.isNotEmpty(dtJurisdiction.getRegions())){
            JSONArray regions = JSONUtil.parseArray(dtJurisdiction.getRegions());
            for (int i = 0; i < regions.size(); i++) {
                DtJurisdictionRegion region = new DtJurisdictionRegion();
                region.setJuridId(dtJurisdiction.getJurid());
                region.setCoordinates(regions.get(i).toString());
                dtJurisdictionRegionMapper.insertDtJurisdictionRegion(region);
            }
        }

        return dtJurisdictionMapper.updateDtJurisdiction(dtJurisdiction);
    }

    /**
     * 批量删除管辖机构，本手工维护
     * 
     * @param jurids 需要删除的管辖机构，本手工维护主键
     * @return 结果
     */
    @Override
    @Transactional
    public int deleteDtJurisdictionByJurids(String jurids)
    {
        String[] ids = Convert.toStrArray(jurids);
        for (String id : ids) {
            dtJurisdictionRegionMapper.deleteRegionByJuridId(Long.valueOf(id));
        }
        return dtJurisdictionMapper.deleteDtJurisdictionByJurids(Convert.toStrArray(jurids));
    }

    /**
     * 删除管辖机构，本手工维护信息
     * 
     * @param jurid 管辖机构，本手工维护主键
     * @return 结果
     */
    @Override
    public int deleteDtJurisdictionByJurid(Long jurid)
    {
        dtJurisdictionRegionMapper.deleteRegionByJuridId(jurid);
        return dtJurisdictionMapper.deleteDtJurisdictionByJurid(jurid);
    }

    /**
     * 查询管辖机构，本手工维护树列表
     * 
     * @return 所有管辖机构，本手工维护信息
     */
    @Override
    public List<Ztree> selectDtJurisdictionTree()
    {
        DtJurisdiction jurisdiction = new DtJurisdiction();
        if(!ShiroUtils.getSysUser().isAdmin()){
            List<Long> jurids = dtJurisdictionMapper.selectJuridsByUserid(ShiroUtils.getSysUser().getUserId());

            jurisdiction.setJurids(jurids);
        }
        List<DtJurisdiction> dtJurisdictionList = dtJurisdictionMapper.selectDtJurisdictionList(jurisdiction);
        List<Ztree> ztrees = new ArrayList<Ztree>();
        for (DtJurisdiction dtJurisdiction : dtJurisdictionList)
        {
            Ztree ztree = new Ztree();
            ztree.setId(dtJurisdiction.getJurid());
            ztree.setpId(dtJurisdiction.getFjurid());
            ztree.setName(dtJurisdiction.getJurname());
            ztree.setTitle(dtJurisdiction.getJurname());
            ztrees.add(ztree);
        }
        return ztrees;
    }

    @Override
    public List<Long> selectChiledcodeList(Long jurid) {
        dtJurisdictionMapper.selectChiledcodeList(jurid);
        List<DtJurisdiction> list = dtJurisdictionMapper.selectChiledcodeList(jurid);
        return list.stream().map(DtJurisdiction::getJurid).collect(Collectors.toList());
    }

    @Override
    public List<Long> selectJuridsByUserid(Long userId) {
        return dtJurisdictionMapper.selectJuridsByUserid(userId);
    }
}
