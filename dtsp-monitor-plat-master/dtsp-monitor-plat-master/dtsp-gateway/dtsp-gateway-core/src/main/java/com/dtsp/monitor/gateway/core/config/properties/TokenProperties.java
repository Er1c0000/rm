package com.dtsp.monitor.gateway.core.config.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.context.annotation.Configuration;

/**
* @ProjectName:  sh-gateway-core
* @Description: 令牌属性
* @Author: mlx99
* @Date: 2022/3/4 11:54
* @version v1.0
*/
@Data
@Configuration
@RefreshScope
@ConfigurationProperties(prefix = "token")
public class TokenProperties {

    // 令牌过期时间
    private long tokenExpire;

    /**
     * 是否只能一处登录
     */
    private boolean isSingle = false;
}
