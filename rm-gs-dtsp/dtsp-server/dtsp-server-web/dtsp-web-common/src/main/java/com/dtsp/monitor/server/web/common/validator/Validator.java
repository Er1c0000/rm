package com.dtsp.monitor.server.web.common.validator;


import com.dtsp.monitor.server.web.common.valid.CollectVaild;

/**
 * @Date 2021/11/4 11:42
 * @Author 30432
 **/
public interface Validator<T, A extends CollectVaild> {
    public boolean validator(T data, A annotation);
}
