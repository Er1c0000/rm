package com.dtsp.monitor.socket.common.framework.session;

import com.dtsp.monitor.socket.common.framework.commons.TcpClientUtils;
import com.dtsp.monitor.socket.common.framework.commons.TcpServerUtils;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import io.netty.channel.Channel;
import io.netty.util.AttributeKey;
import lombok.extern.slf4j.Slf4j;

import java.util.Collection;
import java.util.Map;
import java.util.TreeMap;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:26
 * @Version 1.0
 */
@Slf4j
public class Session {
    public static final AttributeKey<Session> KEY = AttributeKey.newInstance(Session.class.getName());
    protected final Channel channel;
    private volatile int serialNo = 0;
    private volatile int packetNo = 1;
    private volatile boolean isAuth = false;
    private volatile String phone = "";
    private boolean registered = false;
    private String clientId;
    private final long creationTime;
    private volatile long lastAccessedTime;
    private Map<String, Object> attributes;
    private Object subject;
    private Object snapshot;
    private int protocolVersion = 0;
    private SessionManager sessionManager;

    protected Session(Channel channel, SessionManager sessionManager) {
        this.channel = channel;
        this.sessionManager = sessionManager;
        this.creationTime = System.currentTimeMillis();
        this.lastAccessedTime = this.creationTime;
        this.attributes = new TreeMap();
    }

    public void writeObject(Object message) {
        log.info("<<<<<<<<<<消息下发{},{}", this, message);
        this.channel.writeAndFlush(message);
    }

    public int getId() {
        return this.channel.id().hashCode();
    }

    public int serialNo() {
        return this.serialNo;
    }

    public int nextSerialNo() {
        if (this.serialNo >= 65535) {
            this.serialNo = 0;
        }

        return this.serialNo++;
    }

    public int nextPacketNo() {
        if (this.packetNo >= 65535) {
            this.packetNo = 1;
        }

        return this.packetNo++;
    }

    public void setIsAuth(boolean isAuth) {
        this.isAuth = isAuth;
    }

    public boolean isAuth() {
        return this.isAuth;
    }

    public String setPhone(String phone) {
        return this.phone = phone;
    }

    public String getPhone() {
        return this.phone;
    }

    public boolean isRegistered() {
        return this.registered;
    }

    public void register(AbstractHeader header) {
        this.register(header, (Object)null);
    }

    public void register(AbstractHeader header, Object subject) {
        this.clientId = header.getClientId();
        this.registered = true;
        this.subject = subject;
        this.sessionManager.put(this.clientId, this);
    }

    public String getClientId() {
        return this.clientId;
    }

    public long getCreationTime() {
        return this.creationTime;
    }

    public long getLastAccessedTime() {
        return this.lastAccessedTime;
    }

    public long access() {
        this.lastAccessedTime = System.currentTimeMillis();
        return this.lastAccessedTime;
    }

    public Channel getChannel() {
        return this.channel;
    }

    public Collection<String> getAttributeNames() {
        return this.attributes.keySet();
    }

    public Object getAttribute(String name) {
        return this.attributes.get(name);
    }

    public void setAttribute(String name, Object value) {
        this.attributes.put(name, value);
    }

    public Object removeAttribute(String name) {
        return this.attributes.remove(name);
    }

    public Object getSnapshot() {
        return this.snapshot;
    }

    public void setSnapshot(Object snapshot) {
        this.snapshot = snapshot;
    }

    public int getProtocolVersion() {
        return this.protocolVersion;
    }

    public void setProtocolVersion(String clientId, int protocolVersion) {
        this.protocolVersion = protocolVersion;
        this.sessionManager.putVersion(clientId, protocolVersion);
    }

    public void invalidate() {
        if (!this.phone.equals("")) {
            TcpClientUtils.removeClientChannel(this.phone);
            TcpServerUtils.removeMsgByPhone(this.phone);
        }

        this.isAuth = false;
        this.phone = "";
        this.channel.close();
        this.sessionManager.callSessionDestroyedListener(this);
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        } else if (o != null && this.getClass() == o.getClass()) {
            Session that = (Session)o;
            return this.getId() == that.getId();
        } else {
            return false;
        }
    }

    public int hashCode() {
        return this.getId();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(66);
        sb.append("[ip=").append(this.channel.remoteAddress());
        sb.append(", cid=").append(this.clientId);
        sb.append(", reg=").append(this.registered);
        sb.append(']');
        return sb.toString();
    }
}
