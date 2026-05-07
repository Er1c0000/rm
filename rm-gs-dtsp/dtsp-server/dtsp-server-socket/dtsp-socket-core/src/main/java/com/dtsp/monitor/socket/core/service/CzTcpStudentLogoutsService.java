package com.dtsp.monitor.socket.core.service;

import com.dtsp.monitor.socket.common.protocol.t808.T8900_0900_student_logout;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/30 上午8:46
 * @Version 1.0
 */
public interface CzTcpStudentLogoutsService {
    void insert(T8900_0900_student_logout request);
}

