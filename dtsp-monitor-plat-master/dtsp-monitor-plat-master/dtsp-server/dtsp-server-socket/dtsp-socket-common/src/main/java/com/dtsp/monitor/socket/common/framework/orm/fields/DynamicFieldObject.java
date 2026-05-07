package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.BeanMetadata;
import com.dtsp.monitor.socket.common.framework.orm.DynamicField;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:16
 * @Version 1.0
 */
public class DynamicFieldObject<T> extends DynamicField<T> {
    protected BeanMetadata<T> beanMetadata;

    public DynamicFieldObject(Field field, PropertyDescriptor property, BeanMetadata<T> beanMetadata) {
        super(field, property);
        this.beanMetadata = beanMetadata;
    }

    public T readValue(ByteBuf buf, int length) {
        if (length > 0) {
            buf = buf.readSlice(length);
        }

        return this.beanMetadata.decode(buf);
    }

    public void writeValue(ByteBuf buf, T obj) {
        this.beanMetadata.encode(buf, obj);
    }
}
