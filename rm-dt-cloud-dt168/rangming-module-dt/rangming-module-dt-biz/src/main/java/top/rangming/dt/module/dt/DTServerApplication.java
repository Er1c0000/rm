package top.rangming.dt.module.dt;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 项目的启动类
 *
 * @author 芋道源码
 */

@SpringBootApplication
@EnableFeignClients(basePackages = "top.rangming.dt.module.infra.api") // 扫描FileApi
public class DTServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DTServerApplication.class, args);
    }

}