package com.dtsp.monitor.server.web.tocc;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

/**
* @Description: TODO
* @Author: mlx99
* @Date: 2022/4/28 11:24
* @version v1.0
*/
@MapperScan(basePackages = {"com.dtsp.monitor.data.system.pub.mapper"})
@ComponentScan(value = {"com.dtsp.monitor"})
@EnableConfigurationProperties
@EnableAsync(proxyTargetClass = true)
@EnableDiscoveryClient
@EnableSwagger2
@EnableFeignClients(basePackages = {"com.dtsp.monitor.api"})
@SpringBootApplication(exclude= {DataSourceAutoConfiguration.class})
public class ToccWebCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                ToccWebCoreApplication.class,args);
    }

}
