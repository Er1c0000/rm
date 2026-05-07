package com.dtsp.monitor.socket.core;

import lombok.extern.slf4j.Slf4j;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
* @ProjectName:
* @Description: TODO
* @Author: mlx99
* @Date: 2022/8/17 9:50
* @version v1.0
*/
@Slf4j
@SpringBootApplication(scanBasePackages = {"com.dtsp.monitor"})
@MapperScan(basePackages = {"com.dtsp.monitor.data.system.**.mapper"})
@EnableConfigurationProperties
@EnableDiscoveryClient
@EnableFeignClients(basePackages = {"com.dtsp.monitor.api.file","com.dtsp.monitor.api.face"})
@EnableScheduling
@EnableAsync(proxyTargetClass = true)
public class SocketApplication {


    public static void main(String[] args) {
        /**
         *	 启动不使用web端口
         */
        //new SpringApplicationBuilder(XakDeviceApplication.class).web(WebApplicationType.NONE).run(args);
        SpringApplication.run(SocketApplication.class, args);
        System.out.println("web服务启动完成");
        System.out.println("选择发送的消息：0.平台登录 1.平台登出 2.命令上报学时记录 3.立即拍照 4.查询照片 5.上传指定照片 6.设置计时终端应用参数 7.设置禁训状态 8.查询计时终端应用参数 9.设置终端参数 10.查询终端参数 11.查询指定终端参数 12.终端控制 13.临时位置跟踪控制");
    }

}
