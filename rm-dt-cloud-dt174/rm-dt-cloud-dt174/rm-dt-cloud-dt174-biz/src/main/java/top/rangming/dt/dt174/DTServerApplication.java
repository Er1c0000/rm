package top.rangming.dt.dt174;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

/**
 * 项目的启动类
 *
 * @author 芋道源码
 */

@SpringBootApplication
@EnableFeignClients(basePackages = "top.rangming.dt.infra.api") // 扫描FileApi
@MapperScan("top.rangming.dt.dt174.dal.mysql") // 扫描MyBatis的Mapper接口
public class DTServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(DTServerApplication.class, args);
    }

}