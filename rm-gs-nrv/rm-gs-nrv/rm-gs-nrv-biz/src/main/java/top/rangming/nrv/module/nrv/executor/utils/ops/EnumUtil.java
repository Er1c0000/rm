package top.rangming.nrv.module.nrv.executor.utils.ops;

import cn.hutool.core.util.ObjectUtil;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

public class EnumUtil {
    public static <T> Map<Object, String> enumToMap(Class<T> enumT, String... methodNames) {
        Map<Object, String> enumMap = new HashMap();
        if (!enumT.isEnum()) {
            return enumMap;
        } else {
            T[] enums = (T[])enumT.getEnumConstants();
            if (enums != null && enums.length > 0) {
                int count = methodNames.length;
                String valueMethod = "getValue";
                String keyMethod = "getMsg";
                if (count >= 1 && !"".equals(methodNames[0])) {
                    valueMethod = methodNames[0];
                }

                if (count == 2 && !"".equals(methodNames[1])) {
                    keyMethod = methodNames[1];
                }

                int i = 0;

                for(int len = enums.length; i < len; ++i) {
                    T obj = (T)enums[i];

                    try {
                        Object resultValue = getMethodValue(valueMethod, obj);
                        if (!"".equals(resultValue)) {
                            Object resultMsg = getMethodValue(keyMethod, obj);
                            if ("".equals(resultMsg)) {
                                resultMsg = obj;
                            }

                            enumMap.put(resultValue, resultMsg + "");
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                return enumMap;
            } else {
                return enumMap;
            }
        }
    }

    public static <T, C> C getValueByMsg(Class<T> enumT, String msg, Class<C> valueC, String... methodNames) {
        C methodValue = null;
        if (!enumT.isEnum()) {
            return methodValue;
        } else {
            T[] enums = (T[])enumT.getEnumConstants();
            if (enums != null && enums.length > 0) {
                int count = methodNames.length;
                String valueMethod = "getValue";
                String keyMethod = "getMsg";
                if (count >= 1 && !"".equals(methodNames[0])) {
                    valueMethod = methodNames[0];
                }

                if (count == 2 && !"".equals(methodNames[1])) {
                    keyMethod = methodNames[1];
                }

                int i = 0;

                for(int len = enums.length; i < len; ++i) {
                    T obj = (T)enums[i];

                    try {
                        Object resultMsg = getMethodValue(keyMethod, obj);
                        if ("".equals(resultMsg)) {
                            resultMsg = obj;
                        }

                        if (resultMsg.equals(msg)) {
                            methodValue = (C)getMethodValue(valueMethod, obj);
                            break;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                return methodValue;
            } else {
                return methodValue;
            }
        }
    }

    public static <T> String getMsgByValue(Class<T> enumT, Object value, String... methodNames) {
        String msg = null;
        if (!enumT.isEnum()) {
            return msg;
        } else {
            T[] enums = (T[])enumT.getEnumConstants();
            if (enums != null && enums.length > 0) {
                int count = methodNames.length;
                String valueMethod = "getValue";
                String keyMethod = "getMsg";
                if (count >= 1 && !"".equals(methodNames[0])) {
                    valueMethod = methodNames[0];
                }

                if (count == 2 && !"".equals(methodNames[1])) {
                    keyMethod = methodNames[1];
                }

                int i = 0;

                for(int len = enums.length; i < len; ++i) {
                    T obj = (T)enums[i];

                    try {
                        Object methodValue = getMethodValue(valueMethod, obj);
                        if (ObjectUtil.isNull(methodValue)) {
                            return msg;
                        }

                        if (methodValue.equals(value)) {
                            msg = (String)getMethodValue(keyMethod, obj);
                            break;
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                }

                return msg;
            } else {
                return msg;
            }
        }
    }

    private static <T> Object getMethodValue(String methodName, T obj, Object... args) throws Exception {
        // 1. 获取对象的类
        Class<?> clazz = obj.getClass();
        // 2. 根据方法名和参数类型数组，获取Method对象
        Class<?>[] parameterTypes = new Class[args.length];
        for (int i = 0; i < args.length; i++) {
            parameterTypes[i] = args[i].getClass();
        }
        Method method = clazz.getMethod(methodName, parameterTypes);
        // 3. 设置方法为可访问（防止是private方法）
        method.setAccessible(true);
        // 4. 调用方法并返回结果
        return method.invoke(obj, args);
    }
}