package com.dtsp.monitor.server.web.common.valid;

import com.dtsp.monitor.server.web.common.validator.LengthValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;

@Target({ METHOD, FIELD, ANNOTATION_TYPE, CONSTRUCTOR, PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = {LengthValidator.class})
public @interface LengthValid {

    boolean required() default true;

    /**
     * 字节长度
     *
     * @return
     */
    int byteLength() default 0;

    /**
     * 字符长度
     *
     * @return
     */
    int length() default 0;

    String message() default "字段超长";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};





}
