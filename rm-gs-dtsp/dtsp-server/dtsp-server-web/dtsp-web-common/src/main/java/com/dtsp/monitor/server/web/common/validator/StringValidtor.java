package com.dtsp.monitor.server.web.common.validator;


import com.dtsp.monitor.server.web.common.valid.CollectVaild;
import org.apache.commons.lang3.StringUtils;


/**
 * @Date 2021/11/4 12:31
 * @Author 30432
 **/
public class StringValidtor<T extends String, A extends CollectVaild> implements Validator<T, A> {
    @Override
    public boolean validator(T data, A annotation) {
        if (StringUtils.isBlank(data)) {
            if (annotation.dataIsEmpty()) {
                return true;
            }
            return false;
        }
        if (annotation.max() > 0 && data.length() > annotation.max()) {
            return false;
        }
        return true;
    }
}
