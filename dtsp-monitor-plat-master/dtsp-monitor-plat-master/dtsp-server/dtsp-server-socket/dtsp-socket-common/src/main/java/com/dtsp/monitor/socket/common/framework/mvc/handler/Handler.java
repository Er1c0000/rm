package com.dtsp.monitor.socket.common.framework.mvc.handler;

import com.dtsp.monitor.socket.common.framework.orm.model.AbstractHeader;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;
import sun.reflect.generics.reflectiveObjects.ParameterizedTypeImpl;

import java.lang.reflect.Method;
import java.lang.reflect.Type;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 上午11:41
 * @Version 1.0
 */

public abstract class Handler {
    public static final int MESSAGE = 0;
    public static final int SESSION = 1;
    public static final int HEADER = 2;
    public final Object targetObject;
    public final Method targetMethod;
    public final int[] parameterTypes;
    public final boolean returnVoid;
    public final String desc;

    public Handler(Object targetObject, Method targetMethod, String desc) {
        this.targetObject = targetObject;
        this.targetMethod = targetMethod;
        this.returnVoid = targetMethod.getReturnType().isAssignableFrom(Void.TYPE);
        this.desc = desc;
        Type[] types = targetMethod.getGenericParameterTypes();
        int[] parameterTypes = new int[types.length];

        try {
            for(int i = 0; i < types.length; ++i) {
                Type type = types[i];
                Class clazz;
                if (type instanceof ParameterizedTypeImpl) {
                    clazz = (Class)((ParameterizedTypeImpl)type).getActualTypeArguments()[0];
                } else {
                    clazz = (Class)type;
                }

                if (AbstractMessage.class.isAssignableFrom(clazz)) {
                    parameterTypes[i] = 0;
                } else if (AbstractHeader.class.isAssignableFrom(clazz)) {
                    parameterTypes[i] = 2;
                } else if (Session.class.isAssignableFrom(clazz)) {
                    parameterTypes[i] = 1;
                }
            }
        } catch (Exception var9) {
            Exception e = var9;
            throw new RuntimeException(e);
        }

        this.parameterTypes = parameterTypes;
    }

    public <T extends AbstractMessage> T invoke(T request, Session session) throws Exception {
        Object[] args = new Object[this.parameterTypes.length];

        for(int i = 0; i < this.parameterTypes.length; ++i) {
            int type = this.parameterTypes[i];
            switch (type) {
                case 0:
                    args[i] = request;
                    break;
                case 1:
                    args[i] = session;
                    break;
                case 2:
                    args[i] = request.getHeader();
            }
        }

        return (T)this.targetMethod.invoke(this.targetObject, args);
    }

    public String toString() {
        return this.desc;
    }
}
