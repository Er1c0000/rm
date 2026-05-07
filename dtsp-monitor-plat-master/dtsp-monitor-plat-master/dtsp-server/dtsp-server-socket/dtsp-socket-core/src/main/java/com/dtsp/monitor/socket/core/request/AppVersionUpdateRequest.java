package com.dtsp.monitor.socket.core.request;

import com.dtsp.monitor.socket.core.annotation.FieldLength;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @version v1.0
 * @Description: TODO  设备更新
 * @Author: mlx99
 * @Date: 2022/8/24 17:43
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AppVersionUpdateRequest {

    /***
     * 已保存的上一包固件包号
     */
    @FieldLength(len = 2)
    private Integer no;

}
