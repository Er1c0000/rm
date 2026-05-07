package com.dtsp.monitor.server.task;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
* @ProjectName: 
* @Description: TODO
* @Author: mlx99
* @Date: 2022/5/12 10:32
* @version v1.0
*/
@SpringBootApplication(scanBasePackages = {"com.dtsp.monitor"})
@MapperScan(basePackages = {"com.dtsp.monitor.data.system.**.mapper"})
@EnableConfigurationProperties
@EnableScheduling
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.dtsp.monitor.api"})
public class DtspTaskApplication {

    public static void main(String[] args) {
        SpringApplication.run(DtspTaskApplication.class,args);
    }
}
