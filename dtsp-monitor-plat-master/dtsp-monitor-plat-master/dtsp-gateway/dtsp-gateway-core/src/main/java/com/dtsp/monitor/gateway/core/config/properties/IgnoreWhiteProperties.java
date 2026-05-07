package com.dtsp.monitor.gateway.core.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
* @ProjectName:  sh-gateway-core
* @Description: 白名单配置
* @Author: mlx99
* @Date: 2022/3/4 11:54
* @version v1.0
*/
@Data
@Component
@RefreshScope
@ConfigurationProperties(prefix = "ignore")
public class IgnoreWhiteProperties
{
    /**
     * 存放白名单，允许直接通过网关
     */
    private List<String> whiteList = new ArrayList<>();
}