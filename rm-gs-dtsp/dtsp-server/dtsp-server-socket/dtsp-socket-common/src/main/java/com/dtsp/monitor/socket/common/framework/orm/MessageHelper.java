package com.dtsp.monitor.socket.common.framework.orm;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/27 下午5:06
 * @Version 1.0
 */

public class MessageHelper {
    private static volatile boolean Initial = false;
    private static LoadStrategy LOAD_STRATEGY;

    public MessageHelper() {
    }

    public static void initial(String basePackage) {
        if (!Initial) {
            Class var1 = MessageHelper.class;
            synchronized(MessageHelper.class) {
                if (!Initial) {
                    Initial = true;
                    LOAD_STRATEGY = new DefaultLoadStrategy(basePackage);
                }
            }
        }

    }

    public static BeanMetadata getBeanMetadata(Object typeId, int version) {
        return LOAD_STRATEGY.getBeanMetadata(typeId, version);
    }

    public static BeanMetadata getBeanMetadata(Class<?> typeClass, int version) {
        return LOAD_STRATEGY.getBeanMetadata(typeClass, version);
    }

    public static final Class<?> getHeaderClass() {
        return LOAD_STRATEGY.getHeaderClass();
    }
}
