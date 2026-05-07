package com.dtsp.monitor.socket.common.framework.mvc;

import com.dtsp.monitor.socket.common.framework.mvc.annotation.Endpoint;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;

import java.util.Iterator;
import java.util.Map;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午12:02
 * @Version 1.0
 */
@Slf4j
public class SpringHandlerMapping extends AbstractHandlerMapping implements ApplicationContextAware {

    public void setApplicationContext(ApplicationContext applicationContext) throws BeansException {
        Map<String, Object> endpoints = applicationContext.getBeansWithAnnotation(Endpoint.class);
        Iterator var3 = endpoints.values().iterator();
        log.info("-->{}", endpoints);
        while(var3.hasNext()) {
            Object bean = var3.next();
            super.registerHandlers(bean);
        }
    }
}

