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
public class FieldInt8 extends BasicField<Integer> {
    public FieldInt8(Field field, PropertyDescriptor property) {
        super(field, property);
    }

    public Integer readValue(ByteBuf buf, int length) {
        return Integer.valueOf(buf.readUnsignedByte());
    }

    public void writeValue(ByteBuf buf, Integer value) {
        buf.writeByte(value);
    }
}
