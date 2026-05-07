package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.DynamicField;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:15
 * @Version 1.0
 */

public class DynamicFieldBytes extends DynamicField<byte[]> {
    public DynamicFieldBytes(Field field, PropertyDescriptor property) {
        super(field, property);
    }

    public byte[] readValue(ByteBuf buf, int length) {
        if (length < 0) {
            length = buf.readableBytes();
        }

        byte[] bytes = new byte[length];
        buf.readBytes(bytes);
        return bytes;
    }

    public void writeValue(ByteBuf buf, byte[] value) {
        if (this.length < 0) {
            buf.writeBytes(value);
        } else {
            buf.writeBytes(value, 0, this.length);
        }

    }
}
