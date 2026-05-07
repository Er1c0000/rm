package com.dtsp.monitor.socket.common.framework.session;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:26
 * @Version 1.0
 */
public interface SessionListener {
    default void sessionCreated(Session session) {
    }

    default void sessionDestroyed(Session session) {
    }
}

