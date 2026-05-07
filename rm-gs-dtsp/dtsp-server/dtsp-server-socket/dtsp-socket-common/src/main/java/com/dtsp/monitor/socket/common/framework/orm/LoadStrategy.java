package com.dtsp.monitor.socket.common.framework.orm;

import com.dtsp.monitor.socket.common.annotation.Field;
import com.dtsp.monitor.socket.common.annotation.Fs;
import com.dtsp.monitor.socket.common.framework.orm.model.DataType;

import java.beans.BeanInfo;
import java.beans.IntrospectionException;
import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.util.*;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:06
 * @Version 1.0
 */

public abstract class LoadStrategy {
    public LoadStrategy() {
    }

    public abstract Class<?> getHeaderClass();

    public abstract BeanMetadata getBeanMetadata(Object typeId, int version);

    public abstract <T> BeanMetadata<T> getBeanMetadata(Class<T> typeClass, int version);

    protected static void initClass(Map<String, Map<Integer, BeanMetadata>> root, Class<?> typeClass) {
        Map<Integer, BeanMetadata> beanMetadataMap = (Map)root.get(typeClass.getName());
        if (beanMetadataMap == null) {
            root.put(typeClass.getName(), beanMetadataMap = new HashMap(4));

            BeanInfo beanInfo;
            try {
                beanInfo = Introspector.getBeanInfo(typeClass);
            } catch (IntrospectionException var11) {
                IntrospectionException e = var11;
                throw new RuntimeException(e);
            }

            Map<Integer, List<BasicField>> multiVersionFields = findMultiVersionFields(root, beanInfo);
            Iterator var5 = multiVersionFields.entrySet().iterator();

            while(var5.hasNext()) {
                Map.Entry<Integer, List<BasicField>> entry = (Map.Entry)var5.next();
                Integer version = (Integer)entry.getKey();
                List<BasicField> fieldList = (List)entry.getValue();
                BasicField[] fields = (BasicField[])fieldList.toArray(new BasicField[fieldList.size()]);
                Arrays.sort(fields);
                BeanMetadata beanMetadata = new BeanMetadata(typeClass, version, fields);
                beanMetadataMap.put(version, beanMetadata);
            }

        }
    }

    protected static Map<Integer, List<BasicField>> findMultiVersionFields(Map<String, Map<Integer, BeanMetadata>> root, BeanInfo beanInfo) {
        final PropertyDescriptor[] properties = beanInfo.getPropertyDescriptors();
        Map<Integer, List<BasicField>> multiVersionFields = new TreeMap<Integer, List<BasicField>>() {
            public List<BasicField> get(Object key) {
                List result = (List)super.get(key);
                if (result == null) {
                    super.put((Integer)key, result = new ArrayList(properties.length));
                }

                return (List)result;
            }
        };
        PropertyDescriptor[] var4 = properties;
        int var5 = properties.length;

        for(int var6 = 0; var6 < var5; ++var6) {
            PropertyDescriptor property = var4[var6];
            Method readMethod = property.getReadMethod();
            if (readMethod != null) {
                if (readMethod.isAnnotationPresent(Fs.class)) {
                    Field[] fields = ((Fs)readMethod.getDeclaredAnnotation(Fs.class)).value();
                    Field[] var10 = fields;
                    int var11 = fields.length;

                    for(int var12 = 0; var12 < var11; ++var12) {
                        Field field = var10[var12];
                        fillField(root, multiVersionFields, property, field);
                    }
                } else if (readMethod.isAnnotationPresent(Field.class)) {
                    fillField(root, multiVersionFields, property, (Field)readMethod.getDeclaredAnnotation(Field.class));
                }
            }
        }

        return multiVersionFields;
    }

    protected static void fillField(Map<String, Map<Integer, BeanMetadata>> root, Map<Integer, List<BasicField>> multiVersionFields, PropertyDescriptor propertyDescriptor, Field field) {
        Class<?> typeClass = propertyDescriptor.getPropertyType();
        Method readMethod = propertyDescriptor.getReadMethod();
        int[] versions = field.version();
        BasicField value;
        int[] var8;
        int var9;
        int var10;
        int ver;
        if (field.type() != DataType.OBJ && field.type() != DataType.LIST) {
            value = FieldFactory.create(field, typeClass, propertyDescriptor);
            var8 = versions;
            var9 = versions.length;

            for(var10 = 0; var10 < var9; ++var10) {
                ver = var8[var10];
                ((List)multiVersionFields.get(ver)).add(value);
            }
        } else {
            if (Collection.class.isAssignableFrom(typeClass)) {
                typeClass = (Class)((ParameterizedType)readMethod.getGenericReturnType()).getActualTypeArguments()[0];
            }

            initClass(root, typeClass);
            var8 = versions;
            var9 = versions.length;

            for(var10 = 0; var10 < var9; ++var10) {
                ver = var8[var10];
                BeanMetadata beanMetadata = (BeanMetadata)((Map)root.get(typeClass.getName())).get(ver);
                value = FieldFactory.create(field, typeClass, propertyDescriptor, beanMetadata);
                ((List)multiVersionFields.get(ver)).add(value);
            }
        }

    }
}
