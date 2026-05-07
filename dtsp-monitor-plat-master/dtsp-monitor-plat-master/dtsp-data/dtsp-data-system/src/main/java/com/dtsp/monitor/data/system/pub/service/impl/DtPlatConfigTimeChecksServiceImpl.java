package com.dtsp.monitor.data.system.pub.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.dtsp.monitor.base.common.core.text.Convert;
import com.dtsp.monitor.data.system.pub.domain.DtPlatConfigTimeChecks;
import com.dtsp.monitor.data.system.pub.mapper.DtPlatConfigTimeChecksMapper;
import com.dtsp.monitor.data.system.pub.service.IDtPlatConfigTimeChecksService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class DtPlatConfigTimeChecksServiceImpl extends ServiceImpl<DtPlatConfigTimeChecksMapper, DtPlatConfigTimeChecks> implements IDtPlatConfigTimeChecksService {
    @Autowired
    private DtPlatConfigTimeChecksMapper dtPlatConfigTimeChecksMapper;

 /*   @Resource
    private RedisService redisService;*/

    /**
     * 查询平台配置信息
     *
     * @param id 平台配置信息主键
     * @return 平台配置信息
     */
    @Override
    public DtPlatConfigTimeChecks selectDtPlatConfigTimeChecksById(Long id) {
        return dtPlatConfigTimeChecksMapper.selectDtPlatConfigTimeChecksById(id);
    }

    /**
     * 查询平台配置信息列表
     *
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 平台配置信息
     */
    @Override
    public List<DtPlatConfigTimeChecks> selectDtPlatConfigTimeChecksList(DtPlatConfigTimeChecks dtPlatConfigTimeChecks) {
        return dtPlatConfigTimeChecksMapper.selectDtPlatConfigTimeChecksList(dtPlatConfigTimeChecks);
    }

    /**
     * 新增平台配置信息
     *
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 结果
     */
    @Override
    public int insertDtPlatConfigTimeChecks(DtPlatConfigTimeChecks dtPlatConfigTimeChecks) {
        return dtPlatConfigTimeChecksMapper.insertDtPlatConfigTimeChecks(dtPlatConfigTimeChecks);
    }

    /**
     * 修改平台配置信息
     *
     * @param dtPlatConfigTimeChecks 平台配置信息
     * @return 结果
     */
    @Override
    public int updateDtPlatConfigTimeChecks(DtPlatConfigTimeChecks dtPlatConfigTimeChecks) {
        return dtPlatConfigTimeChecksMapper.updateDtPlatConfigTimeChecks(dtPlatConfigTimeChecks);
    }

    /**
     * 批量删除平台配置信息
     *
     * @param ids 需要删除的平台配置信息主键
     * @return 结果
     */
    @Override
    public int deleteDtPlatConfigTimeChecksByIds(String ids) {
        return dtPlatConfigTimeChecksMapper.deleteDtPlatConfigTimeChecksByIds(Convert.toStrArray(ids));
    }

    /**
     * 删除平台配置信息信息
     *
     * @param id 平台配置信息主键
     * @return 结果
     */
    @Override
    public int deleteDtPlatConfigTimeChecksById(Long id) {
        return dtPlatConfigTimeChecksMapper.deleteDtPlatConfigTimeChecksById(id);
    }

    @Override
    public String getValueByCode(String configCode) {
        //如果redis缓存中存在，就用缓存的数据
       /* String configValue = (String) redisService.getCacheObject(configCode);
        if (StringUtils.isNotEmpty(configValue)) {
            return configValue;
        }*/
        DtPlatConfigTimeChecks config = this.getOne(new LambdaQueryWrapper<DtPlatConfigTimeChecks>().eq(DtPlatConfigTimeChecks::getConfigCode, "time_class_long"));
        if (Objects.nonNull(config)) {
            //   redisService.setCacheObject(configCode, config.getConfigValue());
            return config.getConfigValue();
        }
        return null;
    }

    @Override
    public int changeStatus(DtPlatConfigTimeChecks dtPlatConfigTimeChecks) {
        return dtPlatConfigTimeChecksMapper.changeStatus(dtPlatConfigTimeChecks);
    }
}
