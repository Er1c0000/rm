package com.dtsp.monitor.data.system.pub.mapper;

import java.util.List;
import java.util.Map;
import java.util.Set;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.dtsp.monitor.data.system.pub.domain.DtCity;
import org.apache.ibatis.annotations.Param;
import org.springframework.stereotype.Repository;

/**
 * 城市代码Mapper接口
 * 
 * @author sh
 * @date 2024-06-24
 */
@Repository
public interface DtCityMapper extends BaseMapper<DtCity>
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
     * 删除城市代码
     * 
     * @param id 城市代码主键
     * @return 结果
     */
    public int deleteDtCityById(Long id);

    /**
     * 批量删除城市代码
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtCityByIds(String[] ids);

    Map<String,String> selectCity(@Param("code")String code);

    DtCity getCityByCode(@Param("code")String code);

    List<DtCity> selectCityByCodes(Set<String> codes);

}
