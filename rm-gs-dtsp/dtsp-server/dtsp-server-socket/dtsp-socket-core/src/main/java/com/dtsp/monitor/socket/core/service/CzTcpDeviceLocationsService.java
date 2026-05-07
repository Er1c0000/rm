package com.dtsp.monitor.socket.core.service;

import com.dtsp.monitor.socket.common.protocol.t808.T0200;

import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/29 上午10:12
 * @Version 1.0
 */
public interface CzTcpDeviceLocationsService {
    void batchInsert(List<T0200> list);
}
