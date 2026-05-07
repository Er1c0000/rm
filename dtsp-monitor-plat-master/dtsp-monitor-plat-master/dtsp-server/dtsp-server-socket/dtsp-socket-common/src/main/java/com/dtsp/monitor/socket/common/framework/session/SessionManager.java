package com.dtsp.monitor.socket.common.framework.session;

import cn.hutool.cache.Cache;
import cn.hutool.cache.CacheUtil;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFutureListener;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:27
 * @Version 1.0
 */

public class SessionManager {
    private Map<String, Session> sessionMap;
    private Cache<String, Integer> versionCache;
    private ChannelFutureListener remover;
    private SessionListener sessionListener;

    public SessionManager() {
        this.sessionMap = new ConcurrentHashMap();
        this.versionCache = CacheUtil.newFIFOCache(5, 5 * 60 * 1000);
        this.remover = (future) -> {
            Session session = (Session)future.channel().attr(Session.KEY).get();
            if (session != null) {
                this.sessionMap.remove(session.getClientId(), session);
            }

        };
    }

    public SessionManager(SessionListener sessionListener) {
        this();
        this.sessionListener = sessionListener;
    }

    public Session newSession(Channel channel) {
        Session session = new Session(channel, this);
        this.callSessionCreatedListener(session);
        return session;
    }

    protected void callSessionDestroyedListener(Session session) {
        if (this.sessionListener != null) {
            this.sessionListener.sessionDestroyed(session);
        }

    }

    protected void callSessionCreatedListener(Session session) {
        if (this.sessionListener != null) {
            this.sessionListener.sessionCreated(session);
        }

    }

    public Session get(String clientId) {
        return (Session)this.sessionMap.get(clientId);
    }

    public Collection<Session> all() {
        return this.sessionMap.values();
    }

    protected void put(String clientId, Session newSession) {
        Session oldSession = (Session)this.sessionMap.put(clientId, newSession);
        if (!newSession.equals(oldSession)) {
            newSession.channel.closeFuture().addListener(this.remover);
        }

    }

    public void putVersion(String clientId, int version) {
        this.versionCache.put(clientId, version);
    }

    public Integer getVersion(String clientId) {
        return (Integer)this.versionCache.get(clientId);
    }
}
