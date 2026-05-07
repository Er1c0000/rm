package com.dtsp.monitor.socket.common.framework.mvc;

import com.dtsp.monitor.socket.common.framework.mvc.handler.Handler;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 上午11:40
 * @Version 1.0
 */
public interface HandlerMapping {
    Handler getHandler(int messageId);

    Handler getHandler(String messageId);
}
