package com.dtsp.monitor.server.web.common.validator;

import com.dtsp.monitor.server.web.common.valid.IsValidIdentity;
import org.apache.commons.lang3.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

/**
 * 18位身份证信息校验
 */
public class IsValidIdentityValidator implements ConstraintValidator<IsValidIdentity, String> {

	private static String REGEX="^[1-9]\\d{5}(18|19|20|(3\\d))\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|10|20|30|31)\\d{3}[0-9Xx]$";

    @Override
    public void initialize(IsValidIdentity constraintAnnotation) {
       
    }

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
    	if(StringUtils.isBlank(value)) {
			return true;
		}
		return value.matches(REGEX);
    }
}
