package com.dtsp.monitor.server.web.common.validator;


import com.dtsp.monitor.server.web.common.valid.CollectVaild;
import org.apache.commons.collections.CollectionUtils;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.util.Collection;


public class CollectValidator implements ConstraintValidator<CollectVaild, Collection> {

    private CollectVaild collectVaild;

    @Override
    public void initialize(CollectVaild constraintAnnotation) {
        this.collectVaild = constraintAnnotation;

    }

    @Override
    public boolean isValid(Collection collection, ConstraintValidatorContext constraintValidatorContext) {
        if (CollectionUtils.isEmpty(collection)) {
            if (this.collectVaild.isEmpty()) {
                return true;
            }
            return false;
        }
        Class<? extends Validator> vClass = this.collectVaild.vClass();
        Validator validator = null;
        try {
            validator = vClass.newInstance();
        } catch (Exception e) {
        }
        for (Object data : collection) {
            if (validator == null || !validator.validator(data, this.collectVaild)) {
                return false;
            }
        }
        return true;
    }
}
