package com.dtsp.monitor.data.system.pub.service.impl;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.domain.Ztree;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.dtsp.monitor.data.system.pub.mapper.DtCityMapper;
import com.dtsp.monitor.data.system.pub.domain.DtCity;
import com.dtsp.monitor.data.system.pub.service.IDtCityService;
import com.dtsp.monitor.base.common.core.text.Convert;

/**
 * 城市代码Service业务层处理
 *
 * @author sh
 * @date 2024-06-24
 */
@Service
public class DtCityServiceImpl extends ServiceImpl<DtCityMapper, DtCity> implements IDtCityService {
    @Autowired
    private DtCityMapper dtCityMapper;

    /**
     * 查询城市代码
     *
     * @param id 城市代码主键
     * @return 城市代码
     */
    @Override
    public DtCity selectDtCityById(Long id) {
        return dtCityMapper.selectDtCityById(id);
    }

    /**
     * 查询城市代码列表
     *
     * @param dtCity 城市代码
     * @return 城市代码
     */
    @Override
    public List<DtCity> selectDtCityList(DtCity dtCity) {
        return dtCityMapper.selectDtCityList(dtCity);
    }

    /**
     * 新增城市代码
     *
     * @param dtCity 城市代码
     * @return 结果
     */
    @Override
    public int insertDtCity(DtCity dtCity) {
        return dtCityMapper.insertDtCity(dtCity);
    }

    /**
     * 修改城市代码
     *
     * @param dtCity 城市代码
     * @return 结果
     */
    @Override
    public int updateDtCity(DtCity dtCity) {
        return dtCityMapper.updateDtCity(dtCity);
    }

    /**
     * 批量删除城市代码
     *
     * @param ids 需要删除的城市代码主键
     * @return 结果
     */
    @Override
    public int deleteDtCityByIds(String ids) {
        return dtCityMapper.deleteDtCityByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除城市代码信息
     *
     * @param id 城市代码主键
     * @return 结果
     */
    @Override
    public int deleteDtCityById(Long id) {
        return dtCityMapper.deleteDtCityById(id);
    }

    /**
     * 查询城市代码树列表
     *
     * @return 所有城市代码信息
     */
    @Override
    public List<Ztree> selectDtCityTree() {
        List<DtCity> dtCityList = dtCityMapper.selectDtCityList(new DtCity());
        List<Ztree> ztrees = new ArrayList<Ztree>();
        for (DtCity dtCity : dtCityList) {
            Ztree ztree = new Ztree();
            ztree.setId(Long.valueOf(dtCity.getCode()));
            ztree.setpId(Long.valueOf(dtCity.getParentCode()));
            ztree.setName(dtCity.getName());
            ztree.setTitle(dtCity.getName());
            ztrees.add(ztree);
        }
        return ztrees;
    }

    @Override
    public Map<String, String> selectCity(String code) {
        return dtCityMapper.selectCity(code);
    }

    @Override
    public DtCity getCityByCode(String code) {
        return dtCityMapper.getCityByCode(code);
    }

}
