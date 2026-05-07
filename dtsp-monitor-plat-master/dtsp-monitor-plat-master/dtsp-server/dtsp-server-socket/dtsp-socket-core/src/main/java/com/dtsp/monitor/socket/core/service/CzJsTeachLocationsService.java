package com.dtsp.monitor.socket.core.service;

import com.dtsp.monitor.socket.common.protocol.t808.T0200;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午9:03
 * @Version 1.0
 */
public interface CzJsTeachLocationsService {
    /**
     *
     * @param request
     * @param mobile
     * @param type
     * @param tableId
     */
    void insert(String recNum, T0200 request, String mobile, int type, Long tableId);
}
