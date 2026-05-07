package com.dtsp.monitor.socket.core.service;

import com.dtsp.monitor.socket.common.protocol.t808.T0102;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:47
 * @Version 1.0
 */
public interface CzTcpTerminalAuthsService {
    void insert(T0102 request);
}
