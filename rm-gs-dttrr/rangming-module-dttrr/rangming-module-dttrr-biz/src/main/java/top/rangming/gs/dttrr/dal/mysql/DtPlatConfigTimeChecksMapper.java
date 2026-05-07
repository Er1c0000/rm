package top.rangming.gs.dttrr.dal.mysql;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;

import org.apache.ibatis.annotations.Mapper;
import top.rangming.gs.dttrr.dal.dataobject.DtPlatConfigTimeChecks;


import java.util.List;

/**
 * 平台配置信息Mapper接口
 * 
 * @author sh
 * @date 2024-08-14
 */

@Mapper
public interface DtPlatConfigTimeChecksMapper extends BaseMapper<DtPlatConfigTimeChecks>
{
    /**
     * 查询平台配置信息
     * 
     * @param id 平台配置信息主键
     * @return 平台配置信息
     */
    public DtPlatConfigTimeChecks selectDtPlatConfigTimeChecksById(Long id);

    /**
     * 查询平台配置信息列表
     * 
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 平台配置信息集合
     */
    public List<DtPlatConfigTimeChecks> selectDtPlatConfigTimeChecksList(DtPlatConfigTimeChecks dtPlatConfigTimeChecks);

    /**
     * 新增平台配置信息
     * 
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 结果
     */
    public int insertDtPlatConfigTimeChecks(DtPlatConfigTimeChecks dtPlatConfigTimeChecks);

    /**
     * 修改平台配置信息
     * 
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 结果
     */
    public int updateDtPlatConfigTimeChecks(DtPlatConfigTimeChecks dtPlatConfigTimeChecks);

    /**
     * 删除平台配置信息
     * 
     * @param id 平台配置信息主键
     * @return 结果
     */
    public int deleteDtPlatConfigTimeChecksById(Long id);

    /**
     * 批量删除平台配置信息
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteDtPlatConfigTimeChecksByIds(String[] ids);

    int changeStatus(DtPlatConfigTimeChecks dtPlatConfigTimeChecks);
}
