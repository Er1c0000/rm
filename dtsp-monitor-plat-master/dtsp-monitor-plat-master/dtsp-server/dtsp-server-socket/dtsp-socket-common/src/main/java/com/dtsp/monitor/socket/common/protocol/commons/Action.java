package com.dtsp.monitor.socket.common.protocol.commons;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:32
 * @Version 1.0
 */
public interface Action {
    int Clear = 0;
    int Update = 1;
    int Append = 2;
    int Modify = 3;
    int Delete = 4;
}