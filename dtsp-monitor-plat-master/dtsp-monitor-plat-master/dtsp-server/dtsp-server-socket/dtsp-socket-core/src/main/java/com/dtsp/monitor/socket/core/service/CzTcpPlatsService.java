package com.dtsp.monitor.socket.core.service;

import com.dtsp.monitor.socket.common.framework.session.Session;
import com.dtsp.monitor.socket.common.protocol.t808.T01F0;
import com.dtsp.monitor.socket.common.protocol.t808.T01F1;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:46
 * @Version 1.0
 */

public interface CzTcpPlatsService {
    int handleLogin(T01F0 data, Session session);

    void handleLogout(T01F1 data, Session session);
}

