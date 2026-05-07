package com.dtsp.monitor.socket.common.framework.orm.model;

import com.dtsp.monitor.socket.common.framework.session.Session;
import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import org.springframework.data.annotation.Transient;

import java.io.Serializable;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:27
 * @Version 1.0
 */

public abstract class AbstractMessage<T extends AbstractHeader> implements Serializable {
    private transient Session session;
    private T header;
    private String markId;

    public AbstractMessage() {
    }

    public AbstractMessage(T header) {
        this.header = header;
    }

    @Transient
    public Session getSession() {
        return this.session;
    }

    public void setSession(Session session) {
        this.session = session;
    }

    public void setHeader(T header) {
        this.header = header;
    }

    public T getHeader() {
        return this.header;
    }

    public int getMessageId() {
        return this.header == null ? 0 : this.header.getMessageId();
    }

    public void setMarkId(String markId) {
        this.markId = markId;
    }

    public String getMarkId() {
        return this.markId;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(512);
        sb.append(this.header).append(",");
        sb.append((new ReflectionToStringBuilder(this, ToStringStyle.SHORT_PREFIX_STYLE, new StringBuffer(256), (Class)null, true, false, true)).setExcludeFieldNames(new String[]{"header"}));
        return sb.toString();
    }
}
