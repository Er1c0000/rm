package com.dtsp.monitor.data.system.pub.service;

import java.util.List;
import java.util.Map;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.base.common.core.domain.Ztree;
import com.dtsp.monitor.data.system.pub.domain.DtCity;

/**
 * 城市代码Service接口
 * 
 * @author sh
 * @date 2024-06-24
 */
public interface IDtCityService extends IService<DtCity>
{
    /**
     * 查询城市代码
     * 
     * @param id 城市代码主键
     * @return 城市代码
     */
    public DtCity selectDtCityById(Long id);

    /**
     * 查询城市代码列表
     * 
     * @param dtCity 城市代码
     * @return 城市代码集合
     */
    public List<DtCity> selectDtCityList(DtCity dtCity);

    /**
     * 新增城市代码
     * 
     * @param dtCity 城市代码
     * @return 结果
     */
    public int insertDtCity(DtCity dtCity);

    /**
     * 修改城市代码
     * 
     * @param dtCity 城市代码
     * @return 结果
     */
    public int updateDtCity(DtCity dtCity);

    /**
     * 批量删除城市代码
     * 
     * @param ids 需要删除的城市代码主键集合
     * @return 结果
     */
    public int deleteDtCityByIds(String ids);

    /**
     * 删除城市代码信息
     * 
     * @param id 城市代码主键
     * @return 结果
     */
    public int deleteDtCityById(Long id);

    List<Ztree> selectDtCityTree();

    Map<String,String> selectCity(String code);

    DtCity getCityByCode(String district);

}
