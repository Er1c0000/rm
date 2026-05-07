package com.dtsp.monitor.server.web.common.validator;

import org.apache.commons.collections.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import javax.validation.ConstraintViolation;
import javax.validation.Validation;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ValidateUtil {
	public static String doValid(Object o) {
		if(o==null) {
			return "入参不能为空";
		}
		Set<ConstraintViolation<Object>> res= Validation.buildDefaultValidatorFactory().getValidator().validate(o);
		if(CollectionUtils.isEmpty(res)) {
			return null;
		}
		List<String> list=res.stream().map(violation->{
			String msg=violation.getMessage();
			if(StringUtils.isNotBlank(msg)) {
				return msg;
			}else {
				return violation.getPropertyPath().toString()+"不合法";
			}
		}).collect(Collectors.toList());
		return StringUtils.join(list,",");
	}
}
