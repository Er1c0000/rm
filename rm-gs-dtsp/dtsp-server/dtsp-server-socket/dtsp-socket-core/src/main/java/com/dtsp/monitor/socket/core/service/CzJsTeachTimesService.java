package com.dtsp.monitor.socket.core.service;

import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_time_up;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午9:02
 * @Version 1.0
 */
public interface CzJsTeachTimesService {
    void insert(T8900_0900_time_up data);
}