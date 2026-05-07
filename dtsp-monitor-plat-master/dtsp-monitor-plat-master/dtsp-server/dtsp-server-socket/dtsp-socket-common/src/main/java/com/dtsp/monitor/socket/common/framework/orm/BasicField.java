package com.dtsp.monitor.socket.common.framework.orm;

import com.dtsp.monitor.socket.common.annotation.Field;
import io.netty.buffer.ByteBuf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:03
 * @Version 1.0
 */

public abstract class BasicField<T> implements Comparable<BasicField> {
    protected static Logger log = LoggerFactory.getLogger(BasicField.class.getSimpleName());
    protected final int index;
    protected final int length;
    protected final String desc;
    protected final Method readMethod;
    protected final Method writeMethod;
    protected final PropertyDescriptor property;
    protected final Field field;

    public BasicField(Field field, PropertyDescriptor property) {
        this.index = field.index();
        int length = field.length();
        if (length < 0) {
            length = field.type().length;
        }

        this.length = length;
        this.desc = field.desc();
        this.readMethod = property.getReadMethod();
        this.writeMethod = property.getWriteMethod();
        this.field = field;
        this.property = property;
    }

    public abstract T readValue(ByteBuf buf, int length);

    public abstract void writeValue(ByteBuf buf, T value);

    public boolean readTo(ByteBuf buf, Object target) throws Exception {
        if (!buf.isReadable(this.length)) {
            return false;
        } else {
            Object value = this.readValue(buf, this.length);
            this.writeMethod.invoke(target, value);
            return true;
        }
    }

    public void writeTo(Object source, ByteBuf buf) throws Exception {
        Object value = this.readMethod.invoke(source);
        if (value != null) {
            this.writeValue(buf, (T) value);
        }

    }

    public int compareTo(BasicField that) {
        return Integer.compare(this.index, that.index);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(60);
        sb.append('{');
        sb.append("index=").append(this.index);
        sb.append(", length=").append(this.length);
        sb.append(", desc").append(this.desc);
        sb.append(", readMethod=").append(this.readMethod.getName());
        sb.append(", writeMethod=").append(this.writeMethod.getName());
        sb.append('}');
        return sb.toString();
    }
}
