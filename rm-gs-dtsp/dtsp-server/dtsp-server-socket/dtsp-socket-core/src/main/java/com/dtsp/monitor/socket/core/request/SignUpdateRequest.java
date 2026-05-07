package com.dtsp.monitor.socket.core.request;

import com.dtsp.monitor.socket.core.annotation.FieldLength;
import lombok.Data;

/**
 * @version v1.0
 * @Description: TODO   密钥更新
 * @Author: mlx99
 * @Date: 2022/8/17 18:03
 */
@Data
public class SignUpdateRequest {

    /***
     * 标识本次通讯(随机数)
     */
    @FieldLength(len = 6)
    private String jobId;

}
