package com.dtsp.monitor.socket.common.framework.orm.fields;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.framework.orm.BasicField;
import com.dtsp.monitor.socket.common.framework.orm.BeanMetadata;
import io.netty.buffer.ByteBuf;

import java.beans.PropertyDescriptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午10:17
 * @Version 1.0
 */

public class FieldList<T> extends BasicField<List<T>> {
    protected final BeanMetadata<T> beanMetadata;

    public FieldList(Field field, PropertyDescriptor property, BeanMetadata<T> beanMetadata) {
        super(field, property);
        this.beanMetadata = beanMetadata;
    }

    public List<T> readValue(ByteBuf buf, int length) {
        if (!buf.isReadable()) {
            return null;
        } else {
            List<T> list = new ArrayList();

            do {
                T obj = this.beanMetadata.decode(buf);
                if (obj == null) {
                    break;
                }

                list.add(obj);
            } while(buf.isReadable());

            return list;
        }
    }

    public void writeValue(ByteBuf buf, List<T> list) {
        if (list != null && !list.isEmpty()) {
            Iterator var3 = list.iterator();

            while(var3.hasNext()) {
                Object obj = var3.next();
                this.beanMetadata.encode(buf, obj);
            }

        }
    }
}
