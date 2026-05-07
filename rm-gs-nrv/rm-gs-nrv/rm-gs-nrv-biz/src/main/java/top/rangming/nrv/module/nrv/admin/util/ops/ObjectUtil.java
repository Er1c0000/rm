package top.rangming.nrv.module.nrv.admin.util.ops;

import cn.hutool.core.collection.CollUtil;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class ObjectUtil {

    public static <T, C> C getFieldValue(T item, String name, Class<C> clazz) {
        if (item instanceof Map) {
            Map<String, Object> itemMap = (Map)item;
            return (C)itemMap.get(name);
        } else {
            C value = null;
            Field field = null;

            try {
                field = item.getClass().getDeclaredField(name);
                field.setAccessible(true);
                value = (C)field.get(item);
            } catch (SecurityException | IllegalArgumentException | IllegalAccessException | NoSuchFieldException e) {
                ((Exception)e).printStackTrace();
            }

            return value;
        }
    }

    public static <T, C> List<C> getFieldValues(List<T> list, String fieldName, Class<C> clazz) {
        List<C> result = new ArrayList();
        if (CollUtil.isEmpty(list)) {
            return result;
        } else {
            for(T item : list) {
                C value = (C)getFieldValue(item, fieldName, clazz);
                result.add(value);
            }

            return result;
        }
    }
}
