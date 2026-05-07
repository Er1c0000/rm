package com.dtsp.monitor.socket.common.framework.mvc;

import com.dtsp.monitor.socket.common.framework.mvc.annotation.AsyncBatch;
import com.dtsp.monitor.socket.common.framework.mvc.annotation.Mapping;
import com.dtsp.monitor.socket.common.framework.mvc.handler.AsyncBatchHandler;
import com.dtsp.monitor.socket.common.framework.mvc.handler.Handler;
import com.dtsp.monitor.socket.common.framework.mvc.handler.SimpleHandler;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午12:02
 * @Version 1.0
 */
@Slf4j
public abstract class AbstractHandlerMapping implements HandlerMapping {

    private final static Map<String, Handler> handlerMap = new ConcurrentHashMap<>(60);

    public AbstractHandlerMapping() {
    }

    protected synchronized void registerHandlers(Object bean) {
        Class<?> beanClass = bean.getClass();
        Method[] methods = beanClass.getDeclaredMethods();
        if (methods != null) {
            Method[] var4 = methods;
            int var5 = methods.length;

            for(int var6 = 0; var6 < var5; ++var6) {
                Method method = var4[var6];
                Mapping mapping = (Mapping)method.getAnnotation(Mapping.class);
                if (mapping != null) {
                    String desc = mapping.desc();
                    String[] types = mapping.types();
                    AsyncBatch asyncBatch = (AsyncBatch)method.getAnnotation(AsyncBatch.class);
                    Handler handler;
                    if (asyncBatch != null) {
                        handler = new AsyncBatchHandler(bean, method, desc, asyncBatch.poolSize(), asyncBatch.maxElements(), asyncBatch.maxWait());
                    } else {
                        handler = new SimpleHandler(bean, method, desc);
                    }

                    String[] var13 = types;
                    int var14 = types.length;

                    for(int var15 = 0; var15 < var14; ++var15) {
                        String type = var13[var15];
                        this.handlerMap.put(type, handler);
                    }

                }
            }
            log.info("handlerMap：{}", handlerMap);
        }
    }

    public Handler getHandler(int messageId) {
        String msgId = "0x" + StringUtils.leftPad(Integer.toHexString(messageId), 4, "0");
        return (Handler)this.handlerMap.get("0x" + msgId);
    }

    public Handler getHandler(String messageId) {
        return (Handler)this.handlerMap.get(messageId);
    }
}
