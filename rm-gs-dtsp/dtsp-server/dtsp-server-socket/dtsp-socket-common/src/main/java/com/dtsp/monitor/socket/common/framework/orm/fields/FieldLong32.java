package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.BasicField;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:18
 * @Version 1.0
 */
public class FieldLong32 extends BasicField<Long> {
    public FieldLong32(Field field, PropertyDescriptor property) {
        super(field, property);
    }

    public Long readValue(ByteBuf buf, int length) {
        return buf.readUnsignedInt();
    }

    public void writeValue(ByteBuf buf, Long value) {
        buf.writeInt(value.intValue());
    }
}
