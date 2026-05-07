package com.dtsp.monitor.server.web.common.validator;

import com.dtsp.monitor.server.web.common.valid.LetterOrNumber;
import org.apache.commons.lang3.StringUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

public class LetterOrNumberValidator implements ConstraintValidator<LetterOrNumber, String> {
	
	private static String REGEX="^[A-Za-z0-9]+$";

	@Override
	public void initialize(LetterOrNumber constraintAnnotation) {
		
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		if(StringUtils.isBlank(value)) {
			return true;
		}
		return value.matches(REGEX);
	}
	
	

}
