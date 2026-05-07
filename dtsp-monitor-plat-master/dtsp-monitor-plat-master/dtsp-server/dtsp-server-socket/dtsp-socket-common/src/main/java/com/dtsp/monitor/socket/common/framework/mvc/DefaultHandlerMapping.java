package com.dtsp.monitor.socket.common.framework.mvc;

import com.dtsp.monitor.socket.common.framework.commons.ClassUtils;
import com.dtsp.monitor.socket.common.framework.mvc.annotation.Endpoint;

import java.util.Iterator;
import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午11:01
 * @Version 1.0
 */

public class DefaultHandlerMapping extends AbstractHandlerMapping {

    public DefaultHandlerMapping(String endpointPackage) {
        List<Class<?>> endpointClasses = ClassUtils.getClassList(endpointPackage, Endpoint.class);
        Iterator var3 = endpointClasses.iterator();

        while(var3.hasNext()) {
            Class<?> endpointClass = (Class)var3.next();
            try {
                Object bean = endpointClass.newInstance();
                super.registerHandlers(bean);
            } catch (Exception var6) {
                Exception e = var6;
                throw new RuntimeException(e);
            }
        }

    }
}
