package com.dtsp.monitor.socket.core.endpoint;

import com.dtsp.monitor.socket.common.framework.mvc.HandlerInterceptor;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;
import com.dtsp.monitor.socket.common.protocol.t808.T0001;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午12:00
 * @Version 1.0
 */
public class JTHandlerInterceptor implements HandlerInterceptor {
    private static final Logger log = LoggerFactory.getLogger(JTHandlerInterceptor.class.getSimpleName());
    public JTHandlerInterceptor() {
    }
    public AbstractMessage notSupported(AbstractMessage<?> request, Session session) {
        log.warn(">>>>>>>>>>未识别的消息{},{}", session, request);
        AbstractHeader header = request.getHeader();
        T0001 response = new T0001(session.nextSerialNo(), header.getClientId());
        response.setSerialNo(header.getSerialNo());
        response.setReplyId(header.getMessageId());
        response.setResultCode(3);
        log.info("<<<<<<<<<<未识别的消息{},{}", session, response);
        return response;
    }

    public AbstractMessage successful(AbstractMessage<?> request, Session session) {
        AbstractHeader header = request.getHeader();
        T0001 response = new T0001(session.nextSerialNo(), header.getClientId());
        response.setSerialNo(header.getSerialNo());
        response.setReplyId(header.getMessageId());
        response.setResultCode(0);
        return response;
    }

    public AbstractMessage failure(AbstractMessage<?> request, Session session) {
        AbstractHeader header = request.getHeader();
        T0001 response = new T0001(session.nextSerialNo(), header.getClientId());
        response.setSerialNo(header.getSerialNo());
        response.setReplyId(header.getMessageId());
        response.setResultCode(1);
        return response;
    }

    public AbstractMessage error(AbstractMessage<?> request, Session session) {
        AbstractHeader header = request.getHeader();
        T0001 response = new T0001(session.nextSerialNo(), header.getClientId());
        response.setSerialNo(header.getSerialNo());
        response.setReplyId(header.getMessageId());
        response.setResultCode(2);
        return response;
    }

    public AbstractMessage error(AbstractHeader header) {
        T0001 response = new T0001(0, header.getClientId());
        response.setSerialNo(header.getSerialNo());
        response.setReplyId(header.getMessageId());
        response.setResultCode(2);
        return response;
    }

    public AbstractMessage error() {
        T0001 response = new T0001(0, "000");
        response.setSerialNo(0);
        response.setReplyId(0);
        response.setResultCode(2);
        return response;
    }

    public AbstractMessage exceptional(AbstractMessage<?> request, Session session, Exception ex) {
        log.warn(">>>>>>>>>>消息处理异常{},{}", session, request);
        AbstractHeader header = request.getHeader();
        T0001 response = new T0001(session.nextSerialNo(), header.getClientId());
        response.setSerialNo(header.getSerialNo());
        response.setReplyId(header.getMessageId());
        response.setResultCode(1);
        log.info("<<<<<<<<<<异常处理应答{},{}", session, response);
        return response;
    }

    public boolean beforeHandle(AbstractMessage<?> request, Session session) {
        int messageId = request.getMessageId();
        if (messageId != Integer.parseInt("0x0100".substring(2), 16) && messageId != Integer.parseInt("0x0102".substring(2), 16)) {
            if (messageId == Integer.parseInt("0x0200".substring(2), 16)) {
                session.setSnapshot(request);
            }

            return !session.isRegistered() ? true : true;
        } else {
            return true;
        }
    }

    public void afterHandle(AbstractMessage<?> request, AbstractMessage<?> response, Session session) {
    }
}

