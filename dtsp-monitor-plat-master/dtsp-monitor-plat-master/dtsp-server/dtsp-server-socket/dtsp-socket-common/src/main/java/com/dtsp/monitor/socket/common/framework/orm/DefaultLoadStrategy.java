package com.dtsp.monitor.socket.common.framework.orm;

import com.dtsp.monitor.socket.common.annotation.Message;
import com.dtsp.monitor.socket.common.framework.commons.ClassUtils;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.beans.Introspector;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:04
 * @Version 1.0
 */

public class DefaultLoadStrategy extends LoadStrategy {
    private static final Logger log = LoggerFactory.getLogger(DefaultLoadStrategy.class.getSimpleName());
    private Map<String, Map<Integer, BeanMetadata>> typeClassMapping = new HashMap(140);
    private Map<Object, Class<? extends AbstractMessage>> typeIdMapping = new HashMap(64);
    private Class<? extends AbstractHeader> headerClass = null;

    public DefaultLoadStrategy(String basePackage) {
        List<Class<?>> types = ClassUtils.getClassList(basePackage);
        Iterator var3 = types.iterator();

        while(var3.hasNext()) {
            Class<?> type = (Class)var3.next();
            Class<?> aClass = this.getMessageClass(type);
            if (aClass != null) {
                initClass(this.typeClassMapping, aClass);
            }
        }

        Introspector.flushCaches();
    }

    public Class<? extends AbstractHeader> getHeaderClass() {
        return this.headerClass;
    }

    public BeanMetadata getBeanMetadata(Object typeId, int version) {
        Class<? extends AbstractMessage> typeClass = (Class)this.typeIdMapping.get(typeId);
        return typeClass == null ? null : this.getBeanMetadata(typeClass, version);
    }

    public <T> BeanMetadata<T> getBeanMetadata(Class<T> clazz, int version) {
        Map<Integer, BeanMetadata> beanMetadata = (Map)this.typeClassMapping.get(clazz.getName());
        return beanMetadata != null ? (BeanMetadata)beanMetadata.get(version) : null;
    }

    private Class<?> getMessageClass(Class<?> messageClass) {
        Class<?> superclass = messageClass.getSuperclass();
        Class<?> result = null;
        if (superclass != null) {
            if (AbstractMessage.class.isAssignableFrom(superclass)) {
                result = messageClass;
                Message type = (Message)messageClass.getAnnotation(Message.class);
                if (type != null) {
                    String[] values = type.value();
                    String[] var6 = values;
                    int var7 = values.length;

                    for(int var8 = 0; var8 < var7; ++var8) {
                        String value = var6[var8];
                        this.typeIdMapping.put(value, (Class<? extends AbstractMessage>) messageClass);
                    }
                }
            } else if (AbstractHeader.class.isAssignableFrom(superclass)) {
                this.headerClass = (Class<? extends AbstractHeader>) messageClass;
                result = messageClass;
            }
        } else {
            Class<?> enclosingClass = messageClass.getEnclosingClass();
            if (enclosingClass != null) {
                superclass = enclosingClass.getSuperclass();
                if (AbstractMessage.class.isAssignableFrom(superclass)) {
                    result = messageClass;
                }
            }
        }

        return result;
    }
}
