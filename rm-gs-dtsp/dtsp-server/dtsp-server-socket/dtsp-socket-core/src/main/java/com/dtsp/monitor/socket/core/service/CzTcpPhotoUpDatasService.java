package com.dtsp.monitor.socket.core.service;

import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_photo_up_data;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/29 上午10:13
 * @Version 1.0
 */
public interface CzTcpPhotoUpDatasService {
    void insert(T8900_0900_photo_up_data request);
}
