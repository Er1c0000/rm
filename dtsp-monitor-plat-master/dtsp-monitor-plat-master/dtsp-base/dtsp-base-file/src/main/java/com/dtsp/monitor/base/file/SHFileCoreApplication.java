package com.dtsp.monitor.base.file;

import com.alibaba.druid.spring.boot.autoconfigure.DruidDataSourceAutoConfigure;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.scheduling.annotation.EnableAsync;

/**
* @Description: TODO
* @Author: mlx99
* @Date: 2022/4/28 11:24
* @version v1.0
*/
@ComponentScan(value = {"com.dtsp.monitor"})
@EnableConfigurationProperties
@EnableAsync(proxyTargetClass = true)
@EnableDiscoveryClient
@SpringBootApplication(exclude= {DataSourceAutoConfiguration.class, DruidDataSourceAutoConfigure.class})
public class SHFileCoreApplication {

    public static void main(String[] args) {
        SpringApplication.run(
                SHFileCoreApplication.class,args);
    }
}
