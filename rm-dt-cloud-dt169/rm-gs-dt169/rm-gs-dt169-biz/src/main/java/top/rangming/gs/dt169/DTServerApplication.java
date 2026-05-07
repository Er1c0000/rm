package top.rangming.gs.dt169;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 项目的启动类
 *
 * @author 芋道源码
 */

@SpringBootApplication
@EnableFeignClients(basePackages = "top.rangming.gs.infra.api") // 扫描FileApi
public class DTServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DTServerApplication.class, args);
    }

}