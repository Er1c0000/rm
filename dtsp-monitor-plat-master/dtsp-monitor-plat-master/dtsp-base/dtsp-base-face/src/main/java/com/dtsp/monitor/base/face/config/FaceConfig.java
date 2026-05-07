package com.dtsp.monitor.base.face.config;

import com.dtsp.monitor.base.face.constant.FaceConstant;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Component;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/7/15 上午10:51
 * @Version 1.0
 */
@Data
@RefreshScope
@Component
@ConfigurationProperties(prefix = FaceConstant.FACE_CONFIG)
public class FaceConfig {
    //密钥
    private String secretKey;
    //访问地址
    private String endpoint;

}
