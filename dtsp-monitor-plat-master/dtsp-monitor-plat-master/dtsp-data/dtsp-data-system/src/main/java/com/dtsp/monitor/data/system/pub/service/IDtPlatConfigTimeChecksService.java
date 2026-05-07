package com.dtsp.monitor.data.system.pub.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.dtsp.monitor.data.system.pub.Vo.ConfigTimeChecksQuery;
import com.dtsp.monitor.data.system.pub.domain.DtPlatConfigTimeChecks;

import java.util.List;

public interface IDtPlatConfigTimeChecksService extends IService<DtPlatConfigTimeChecks> {
    /**
     * 查询平台配置信息
     *
     * @param id 平台配置信息主键
     * @return 平台配置信息
     */
    DtPlatConfigTimeChecks selectDtPlatConfigTimeChecksById(Long id);

    /**
     * 查询平台配置信息列表
     *
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 平台配置信息集合
     */
    List<DtPlatConfigTimeChecks> selectDtPlatConfigTimeChecksList(DtPlatConfigTimeChecks dtPlatConfigTimeChecks);

    /**
     * 新增平台配置信息
     *
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 结果
     */
    int insertDtPlatConfigTimeChecks(DtPlatConfigTimeChecks dtPlatConfigTimeChecks);

    /**
     * 修改平台配置信息
     *
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 结果
     */
    int updateDtPlatConfigTimeChecks(DtPlatConfigTimeChecks dtPlatConfigTimeChecks);

    /**
     * 批量删除平台配置信息
     *
     * @param ids 需要删除的平台配置信息主键集合
     * @return 结果
     */
    int deleteDtPlatConfigTimeChecksByIds(String ids);

    /**
     * 删除平台配置信息信息
     *
     * @param id 平台配置信息主键
     * @return 结果
     */
    int deleteDtPlatConfigTimeChecksById(Long id);


    String getValueByCode(String configCode);

    int changeStatus(DtPlatConfigTimeChecks dtPlatConfigTimeChecks);
}
