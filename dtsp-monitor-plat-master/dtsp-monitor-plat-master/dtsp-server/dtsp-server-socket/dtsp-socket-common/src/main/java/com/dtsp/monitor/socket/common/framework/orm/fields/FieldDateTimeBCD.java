package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.commons.transform.Bcd;
import com.dtsp.monitor.socket.common.framework.orm.BasicField;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;
import java.time.LocalDateTime;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:17
 * @Version 1.0
 */
public class FieldDateTimeBCD extends BasicField<LocalDateTime> {
    public FieldDateTimeBCD(Field field, PropertyDescriptor property) {
        super(field, property);
    }

    public LocalDateTime readValue(ByteBuf buf, int length) {
        byte[] bytes = new byte[length];
        buf.readBytes(bytes);
        return Bcd.toDateTime(bytes);
    }

    public void writeValue(ByteBuf buf, LocalDateTime value) {
        buf.writeBytes(Bcd.from(value));
    }
}
