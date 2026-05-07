package com.dtsp.monitor.socket.common.protocol.commons.transform;

import org.apache.commons.lang3.builder.ReflectionToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午4:43
 * @Version 1.0
 */
public abstract class Attribute {
    public Attribute() {
    }

    public abstract int getAttributeId();

    public abstract <T extends Attribute> T formBytes(byte... bytes);

    public abstract byte[] toBytes();

    public String toString() {
        return ReflectionToStringBuilder.toString(this, ToStringStyle.SHORT_PREFIX_STYLE);
    }
}
