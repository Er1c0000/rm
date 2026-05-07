package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.BasicField;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:17
 * @Version 1.0
 */

public class FieldInt16 extends BasicField<Integer> {
    public FieldInt16(Field field, PropertyDescriptor property) {
        super(field, property);
    }

    public Integer readValue(ByteBuf buf, int length) {
        return buf.readUnsignedShort();
    }

    public void writeValue(ByteBuf buf, Integer value) {
        buf.writeShort(value);
    }
}

