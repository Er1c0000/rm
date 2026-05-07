package com.dtsp.monitor.socket.common.framework.orm;

import io.netty.buffer.ByteBuf;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:04
 * @Version 1.0
 */

public class BeanMetadata<T> {
    protected static Logger log = LoggerFactory.getLogger(BeanMetadata.class.getSimpleName());
    protected final int version;
    protected final int length;
    protected final Class<T> typeClass;
    protected final BasicField[] fields;

    public BeanMetadata(Class<T> typeClass, int version, BasicField[] fields) {
        this.typeClass = typeClass;
        this.version = version;
        this.fields = fields;
        BasicField lastField = fields[fields.length - 1];
        int lastIndex = lastField.index;
        int lastLength = lastField.length < 0 ? 4 : lastField.length;
        this.length = lastIndex + lastLength;
    }

    public int getLength() {
        return this.length;
    }

    public T decode(ByteBuf source) {
        T target = null;
        boolean isEmpty = true;
        BasicField field = null;

        try {
            target = this.typeClass.newInstance();

            for(int i = 0; i < this.fields.length; ++i) {
                field = this.fields[i];
                if (!field.readTo(source, target)) {
                    break;
                }

                isEmpty = false;
            }
        } catch (Exception var6) {
            Exception e = var6;
            log.error("decode error：" + this.typeClass.getName() + field, e);
        }

        return isEmpty ? null : target;
    }

    public void encode(ByteBuf source, Object target) {
        BasicField field = null;

        try {
            for(int i = 0; i < this.fields.length; ++i) {
                field = this.fields[i];
                field.writeTo(target, source);
            }
        } catch (Exception var5) {
            Exception e = var5;
            log.error("encode error: " + target + field, e);
        }

    }

    public String toString() {
        StringBuilder sb = new StringBuilder(48);
        sb.append('{');
        sb.append("typeClass=").append(this.typeClass.getSimpleName());
        sb.append(", version=").append(this.version);
        sb.append(", length=").append(this.length);
        sb.append('}');
        return sb.toString();
    }
}