package com.ruoyi.chouqian.controller;

import com.ruoyi.chouqian.config.WeightConfig;
import com.ruoyi.chouqian.service.impl.WeightConfigService;
import com.ruoyi.common.core.domain.AjaxResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// WeightConfigController.java
@RestController
@RequestMapping("/chouqian/config")
public class WeightConfigController {
    
    @Autowired
    private WeightConfigService weightConfigService;
    
    /**
     * 获取当前权重配置
     */
    @GetMapping("/weight")
    public AjaxResult getWeightConfig() {
        WeightConfig config = weightConfigService.getCurrentConfig();
        return AjaxResult.success(config);
    }
    
    /**
     * 更新权重配置
     */
    @PostMapping("/weight")
    public AjaxResult updateWeightConfig(@RequestBody WeightConfig weightConfig) {
        weightConfigService.updateConfig(weightConfig);
        return AjaxResult.success("权重配置更新成功");
    }
}
