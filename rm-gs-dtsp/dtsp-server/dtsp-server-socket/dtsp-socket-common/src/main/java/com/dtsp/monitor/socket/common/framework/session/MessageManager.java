package com.dtsp.monitor.socket.common.framework.session;

import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:26
 * @Version 1.0
 */

public class MessageManager {
    private static final Logger log = LoggerFactory.getLogger(MessageManager.class.getSimpleName());
    private Map<String, SynchronousQueue> topicSubscribers = new ConcurrentHashMap();
    private SessionManager sessionManager;

    public MessageManager(SessionManager sessionManager) {
        this.sessionManager = sessionManager;
    }

    public boolean notify(AbstractMessage<? extends AbstractHeader> message) {
        AbstractHeader header = message.getHeader();
        String clientId = header.getClientId();
        Session session = this.sessionManager.get(clientId);
        if (session == null) {
            log.info("<<<<<<<<<<消息发送失败,未注册,{}", message);
            return false;
        } else {
            header.setSerialNo(session.nextSerialNo());
            session.writeObject(message);
            return true;
        }
    }

    public <T extends AbstractMessage> T request(AbstractMessage<? extends AbstractHeader> request, Class<T> clazz) {
        return this.request(request, clazz, 20000L);
    }

    public <T extends AbstractMessage> T request(AbstractMessage<? extends AbstractHeader> request, Class<T> clazz, long timeout) {
        AbstractHeader header = request.getHeader();
        String clientId = header.getClientId();
        Session session = this.sessionManager.get(clientId);
        if (session == null) {
            log.info("<<<<<<<<<<消息发送失败,未注册,{}", request);
            return null;
        } else {
            header.setSerialNo(session.nextSerialNo());
            String key = this.getKey(header, clazz);
            SynchronousQueue syncQueue = this.subscribe(key);
            if (syncQueue == null) {
                log.info("<<<<<<<<<<请勿重复发送,{}", request);
            }

            try {
                session.writeObject(request);
                AbstractMessage var16 = (AbstractMessage)syncQueue.poll(timeout, TimeUnit.MILLISECONDS);
                return (T) var16;
            } catch (InterruptedException var14) {
                InterruptedException e = var14;
                log.warn("<<<<<<<<<<等待响应超时" + session, e);
            } finally {
                this.unsubscribe(key);
            }

            return null;
        }
    }

    public boolean response(AbstractMessage message) {
        SynchronousQueue queue = (SynchronousQueue)this.topicSubscribers.get(this.getKey(message.getHeader(), message.getClass()));
        return queue != null ? queue.offer(message) : false;
    }

    public boolean offerMessage(AbstractMessage message) {
        String key = this.getKey(message.getHeader(), message.getClass());
        SynchronousQueue queue = (SynchronousQueue)this.topicSubscribers.get(key);
        if (key == null) {
            this.topicSubscribers.put(key, queue = new SynchronousQueue());
        }

        return queue.offer(message);
    }

    public <T extends AbstractMessage> T pollMessage(AbstractMessage<? extends AbstractHeader> message, long timeout) {
        AbstractHeader header = message.getHeader();
        String key = this.getKey(header, message.getClass());
        SynchronousQueue syncQueue = this.subscribe(key);

        try {
            AbstractMessage var7 = (AbstractMessage)syncQueue.poll(timeout, TimeUnit.MILLISECONDS);
            return (T) var7;
        } catch (InterruptedException var11) {
        } finally {
            this.unsubscribe(key);
        }

        return null;
    }

    private String getKey(AbstractHeader header, Class clazz) {
        return header.getClientId() + "/" + clazz.getName();
    }

    private SynchronousQueue subscribe(String key) {
        SynchronousQueue queue = null;
        if (!this.topicSubscribers.containsKey(key)) {
            this.topicSubscribers.put(key, queue = new SynchronousQueue());
        }

        return queue;
    }

    private void unsubscribe(String key) {
        this.topicSubscribers.remove(key);
    }
}