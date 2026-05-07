package com.dtsp.monitor.server.web.common.valid;

import com.dtsp.monitor.server.web.common.validator.CollectValidator;
import com.dtsp.monitor.server.web.common.validator.StringValidtor;
import com.dtsp.monitor.server.web.common.validator.Validator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({ FIELD,PARAMETER })
@Retention(RUNTIME)
@Documented
@Constraint(validatedBy = { CollectValidator.class})
public @interface CollectVaild {

    /**
     * 集合内元素值最大长度
     * */
    int max() default 0;

    /**
     * 集合内元素值是否可以为空
     * */
    boolean dataIsEmpty() default false;

    /**
     * 集合是否可以为空
     * */
    boolean isEmpty() default true;

    String message() default "";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};

    /**
     * 集合内元素值校验类
     * */
    Class<? extends Validator> vClass() default StringValidtor.class;

}
