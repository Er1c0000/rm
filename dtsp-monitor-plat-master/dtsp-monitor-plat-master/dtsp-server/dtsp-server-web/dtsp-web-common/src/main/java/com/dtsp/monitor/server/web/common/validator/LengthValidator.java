package com.dtsp.monitor.server.web.common.validator;


import com.dtsp.monitor.server.web.common.exception.BusinessException;
import com.dtsp.monitor.server.web.common.valid.LengthValid;
import org.apache.commons.lang3.ObjectUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;
import java.nio.charset.Charset;

public class LengthValidator implements ConstraintValidator<LengthValid, Object> {

    private final Logger LOGGER = LoggerFactory.getLogger(getClass());

    private final static Charset GBK = Charset.forName("GBK");

    private boolean required = true;

    private int byteLength = 0;

    private int length = 0;

    @Override
    public void initialize(LengthValid caseEntryValid) {
        required = caseEntryValid.required();
        byteLength = caseEntryValid.byteLength();
        length = caseEntryValid.length();
    }

    @Override
    public boolean isValid(Object value, ConstraintValidatorContext context) {
        try{
            if(required){
                if(!ObjectUtils.isEmpty(value)){
                    if(byteLength >0 && value.toString().getBytes(GBK).length > byteLength){
                        return false;
                    }
                    if(length >0 && value.toString().length() > length){
                        return false;
                    }
                }
            }
        }catch (Exception e){
            LOGGER.error("字段长度校验异常",e);
            throw new BusinessException("字段长度校验异常");
        }
        return true;
    }

    public static boolean isValidLen(Object value, int len){
        if(ObjectUtils.isEmpty(value)){
            return false;
        }
        if(value.toString().getBytes(GBK).length <= len){
            return true;
        }
        return false;
    }
}
