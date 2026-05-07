package com.dtsp.monitor.server.web.common.valid;




import com.dtsp.monitor.server.web.common.validator.IsValidIdentityValidator;

import javax.validation.Constraint;
import javax.validation.Payload;
import java.lang.annotation.*;

@Target({ ElementType.METHOD, ElementType.FIELD, ElementType.ANNOTATION_TYPE, ElementType.CONSTRUCTOR,
		ElementType.PARAMETER })
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Constraint(validatedBy = { IsValidIdentityValidator.class })
public @interface IsValidIdentity {

	boolean required() default true;

	String message() default "身份证号码无效";

	Class<?>[] groups() default {};

	Class<? extends Payload>[] payload() default {};
}
