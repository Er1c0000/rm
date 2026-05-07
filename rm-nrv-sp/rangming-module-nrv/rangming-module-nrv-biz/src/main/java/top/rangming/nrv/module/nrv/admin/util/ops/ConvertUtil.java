package top.rangming.nrv.module.nrv.admin.util.ops;

import cn.hutool.core.util.ObjectUtil;
import com.google.common.collect.Lists;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ConvertUtil {
    private static List<Object> filterArray = new ArrayList();
    private static final String[] SENSITIVE_DATAS = new String[]{"legal_phone", "driver_phone", "license_id", "certificate_no", "passenger_phone", "driver_id", "legalPhone", "driverPhone", "licenseId", "certificateNo", "passengerPhone", "driverId"};

    public static String convertToCamelCase(String name) {
        StringBuilder result = new StringBuilder();
        if (name != null && !name.isEmpty()) {
            if (!name.contains("_")) {
                return name.toLowerCase();
            } else {
                String[] camels = name.split("_");

                for(String camel : camels) {
                    if (!camel.isEmpty()) {
                        result.append(camel.substring(0, 1).toUpperCase());
                        result.append(camel.substring(1).toLowerCase());
                    }
                }

                return toLowerCaseFirstOne(result.toString());
            }
        } else {
            return "";
        }
    }

    public static String toLowerCaseFirstOne(String str) {
        return Character.isLowerCase(str.charAt(0)) ? str : Character.toLowerCase(str.charAt(0)) + str.substring(1);
    }

    public static Map<String, Object> convertHumpKey(Map<String, Object> data) {
        if (ObjectUtil.isNull(data)) {
            return null;
        } else {
            Map<String, Object> newMap = new HashMap();

            for(String key : data.keySet()) {
                String newKey = StringKit.underlineToCamel(key);
                Object value = data.get(key);
                if (ObjectUtil.isNotNull(value) && filterArray.contains(value)) {
                    value = "";
                }

                newMap.put(newKey, value);
            }

            data.clear();
            data.putAll(newMap);
            return data;
        }
    }

    public static Map<String, Object> convertToUpperCaseHumpKey(Map<String, Object> data) {
        if (ObjectUtil.isNull(data)) {
            return null;
        } else {
            Map<String, Object> newMap = new HashMap(16);

            for(String key : data.keySet()) {
                String newKey = convertToCamelCase(key);
                Object value = data.get(key);
                if (ObjectUtil.isNotNull(value) && filterArray.contains(value)) {
                    value = "";
                }

                newMap.put(newKey, value);
            }

            data.clear();
            data.putAll(newMap);
            return data;
        }
    }

    public static List<Map<String, Object>> convertHumpKey(List<Map<String, Object>> data) {
        if (ObjectUtil.isNull(data)) {
            return null;
        } else {
            List<Map<String, Object>> newData = Lists.newArrayList();

            for(Map<String, Object> item : data) {
                newData.add(convertHumpKey(item));
            }

            data.clear();
            data.addAll(newData);
            return data;
        }
    }


    public static <T> T mapToObject(Map<String, Object> map, Class<T> beanClass) throws Exception {
        if (map == null) {
            return null;
        } else {
            Object obj = beanClass.newInstance();
            Field[] fields = obj.getClass().getDeclaredFields();

            for(Field field : fields) {
                int mod = field.getModifiers();
                if (!Modifier.isStatic(mod) && !Modifier.isFinal(mod)) {
                    field.setAccessible(true);
                    field.set(obj, map.get(field.getName()));
                }
            }

            return (T)obj;
        }
    }

    public static Map<String, Object> objectToMap(Object obj) {
        if (obj == null) {
            return null;
        } else {
            try {
                Map<String, Object> map = new HashMap();
                Field[] declaredFields = obj.getClass().getDeclaredFields();

                for(Field field : declaredFields) {
                    field.setAccessible(true);
                    Object value = field.get(obj);
                    if (ObjectUtil.isNotNull(value) && filterArray.contains(value)) {
                        value = "";
                    }

                    map.put(field.getName(), value);
                }

                return map;
            } catch (IllegalAccessException var8) {
                return null;
            }
        }
    }

    static {
        filterArray.add("undefined");
        filterArray.add("null");
        filterArray.add("unknown");
    }
}