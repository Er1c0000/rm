package com.dtsp.monitor.socket.common.framework.mvc.annotation;

import java.lang.annotation.*;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午12:04
 * @Version 1.0
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface AsyncBatch {
    int poolSize() default 2;

    int maxElements() default 400;

    int maxWait() default 1000;
}
