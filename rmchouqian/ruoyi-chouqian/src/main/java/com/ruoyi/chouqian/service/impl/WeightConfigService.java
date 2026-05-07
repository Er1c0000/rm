package com.ruoyi.chouqian.service.impl;

import com.ruoyi.chouqian.config.WeightConfig;
import com.ruoyi.chouqian.service.IWeightConfigService;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Getter
@Service
public class WeightConfigService implements IWeightConfigService {
    private WeightConfig currentConfig = new WeightConfig(0.5, 0.5); // 默认权重

    public WeightConfig getCurrentConfig() {
        return currentConfig;
    }

    @Override
    public void updateConfig(WeightConfig newConfig) {
        this.currentConfig = newConfig;
    }
}
