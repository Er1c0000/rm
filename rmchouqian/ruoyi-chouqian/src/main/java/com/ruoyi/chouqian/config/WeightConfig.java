package com.ruoyi.chouqian.config;

import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Data
public class WeightConfig {
    // getters and setters
    private double drawCountWeight;     // 抽中次数权重比例
    private double timeIntervalWeight;  // 时间间隔权重比例
    // 可以继续添加其他权重项
    // private double departmentWeight; // 部门权重比例
    // private double skillWeight;      // 技能权重比例

    // 构造函数、getter和setter方法
    public WeightConfig(double drawCountWeight, double timeIntervalWeight) {
        this.drawCountWeight = drawCountWeight;
        this.timeIntervalWeight = timeIntervalWeight;
    }

}
