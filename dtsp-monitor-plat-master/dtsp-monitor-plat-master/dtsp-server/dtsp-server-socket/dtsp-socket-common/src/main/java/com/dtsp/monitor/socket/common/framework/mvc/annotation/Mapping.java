package com.dtsp.monitor.socket.common.framework.mvc.annotation;

import java.lang.annotation.*;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午12:03
 * @Version 1.0
 */
@Target({ElementType.METHOD})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Mapping {
    String[] types();

    String desc() default "";
}
