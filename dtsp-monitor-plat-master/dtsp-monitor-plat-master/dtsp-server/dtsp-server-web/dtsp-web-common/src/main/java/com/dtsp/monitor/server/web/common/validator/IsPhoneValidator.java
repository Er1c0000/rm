package com.dtsp.monitor.server.web.common.validator;

import com.dtsp.monitor.server.web.common.valid.IsPhone;
import org.apache.commons.lang3.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class IsPhoneValidator implements ConstraintValidator<IsPhone, String> {



	private static String REGEX="^[1][3-9][0-9]{9}$";

	@Override
	public void initialize(IsPhone constraintAnnotation) {
	
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if(StringUtils.isBlank(value)) {
			return true;
		}
		return value.matches(REGEX);

	}
}
