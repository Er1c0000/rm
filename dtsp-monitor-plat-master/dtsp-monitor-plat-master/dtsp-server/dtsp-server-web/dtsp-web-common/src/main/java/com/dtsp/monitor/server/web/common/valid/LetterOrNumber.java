package com.dtsp.monitor.server.web.common.valid;

import com.dtsp.monitor.server.web.common.validator.LetterOrNumberValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR,
        ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = {LetterOrNumberValidator.class})
public @interface LetterOrNumber {
    boolean required() default true;

    String message() default "请输入字母和数字组合";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
