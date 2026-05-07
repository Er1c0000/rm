package com.dtsp.monitor.socket.common.framework.orm.model;

import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:22
 * @Version 1.0
 */
public class RawMessage<T extends AbstractHeader> extends AbstractMessage<T> {
    private byte[] payload;

    public RawMessage() {
    }

    public RawMessage(T header) {
        super(header);
    }

    public byte[] getPayload() {
        return this.payload;
    }

    public void setPayload(byte[] payload) {
        this.payload = payload;
    }

    public String toString() {
        return ReflectionToStringBuilder.toString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
