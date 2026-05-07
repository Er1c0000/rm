package com.dtsp.monitor.gateway.core.config;

import com.alibaba.csp.sentinel.adapter.gateway.sc.SentinelGatewayFilter;
import com.dtsp.monitor.gateway.core.handle.SentinelFallbackHandler;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
* @ProjectName:  sh-gateway-core
* @Description: 网关配置
* @Author: mlx99
* @Date: 2022/3/4 11:55
* @version v1.0
*/
@Component
@Configuration
public class GatewayConfig {

    @Bean
    @Order(Ordered.HIGHEST_PRECEDENCE)
    public SentinelFallbackHandler sentinelGatewayExceptionHandler()
    {
        return new SentinelFallbackHandler();
    }

    @Bean
    @Order(-1)
    public GlobalFilter sentinelGatewayFilter()
    {
        System.out.println("sentinelGatewayFilter");
        return new SentinelGatewayFilter();
    }


}
