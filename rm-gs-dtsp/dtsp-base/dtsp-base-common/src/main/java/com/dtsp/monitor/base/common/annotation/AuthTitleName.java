package com.dtsp.monitor.base.common.annotation;

import com.dtsp.monitor.base.common.enums.OrderTitleEnum;

import java.lang.annotation.*;

/***
 * 指定注解类
 */
@Documented
@Retention(RetentionPolicy.RUNTIME)
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
public @interface AuthTitleName {

    OrderTitleEnum value() default OrderTitleEnum.NONE;

}
