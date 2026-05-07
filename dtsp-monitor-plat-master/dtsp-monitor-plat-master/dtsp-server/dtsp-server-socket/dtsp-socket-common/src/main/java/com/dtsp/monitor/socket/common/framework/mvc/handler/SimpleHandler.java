package com.dtsp.monitor.socket.common.framework.mvc.handler;

import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;

import java.lang.reflect.Method;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午12:04
 * @Version 1.0
 */
public class SimpleHandler extends Handler {
    public SimpleHandler(Object actionClass, Method actionMethod, String desc) {
        super(actionClass, actionMethod, desc);
    }

    public AbstractMessage invoke(AbstractMessage request, Session session) throws Exception {
        return super.invoke(request, session);
    }
}