package com.dtsp.monitor.socket.common.framework.mvc;

import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 上午11:39
 * @Version 1.0
 */

public interface HandlerInterceptor {
    AbstractMessage notSupported(AbstractMessage<?> request, Session session);

    boolean beforeHandle(AbstractMessage<?> request, Session session);

    AbstractMessage successful(AbstractMessage<?> request, Session session);

    AbstractMessage failure(AbstractMessage<?> request, Session session);

    AbstractMessage error(AbstractMessage<?> request, Session session);

    AbstractMessage error(AbstractHeader header);

    AbstractMessage error();

    void afterHandle(AbstractMessage<?> request, AbstractMessage<?> response, Session session);

    AbstractMessage exceptional(AbstractMessage<?> request, Session session, Exception e);
}

