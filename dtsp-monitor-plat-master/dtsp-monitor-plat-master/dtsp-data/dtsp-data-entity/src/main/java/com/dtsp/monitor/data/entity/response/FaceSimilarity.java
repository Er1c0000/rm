package com.dtsp.monitor.data.entity.response;

import lombok.Data;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/7/15 上午11:05
 * @Version 1.0
 */
@Data
public class FaceSimilarity {
    /**
     * 是否为同一个人：true-是，false-否
     */
    private Boolean isSimilar;
    /**
     * 相似度值
     */
    private Double similarity;
}
