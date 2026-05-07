package com.dtsp.monitor.socket.common.annotation;

import java.lang.annotation.*;

@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface Message {
    String[] value() default {};

    String desc() default "";
}