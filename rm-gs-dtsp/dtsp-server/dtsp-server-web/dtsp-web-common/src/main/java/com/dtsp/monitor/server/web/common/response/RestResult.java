package com.dtsp.monitor.server.web.common.response;


import com.dtsp.monitor.server.web.common.enums.ResponseCode;
import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;
import java.util.HashMap;

/**
 * REST API统一结果对象.
 *
 * @author linjie
 */
@ApiModel(value = "返回结果", description = "")
public class RestResult<T> implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 返回代码
     */
    @ApiModelProperty(value = "返回代码", required = true, example = "6位长度", notes = "成功：000000")
    private String errorcode;

    /**
     * 错误信息
     */
    @ApiModelProperty(value = "错误信息", required = true)
    private String message;

    /**
     * 返回对象
     */
    private T data;

    public final static String SUCCESS_CODE = "000000";

    public final static String SUCCESS_MSG = "操作成功";

    public final static String SERVICE_UNAVAILABLE_CODE = "000005";

    public final static String SERVICE_UNAVAILABLE = "服务端异常";

    public final static String SERVICE_ERROR_CODE = "500";

    public RestResult() {
    }

    public RestResult(T object) {
        this(SUCCESS_CODE, SUCCESS_MSG, object);
    }

    public RestResult(String code, String message) {
        setErrorcode(code);
        setMessage(message);
    }

    public RestResult(ResponseCode responseCode) {
        setErrorcode(responseCode.getCode());
        setMessage(responseCode.getMsg());
    }

    public RestResult(String code, String message, T object) {
        setErrorcode(code);
        setMessage(message);
        setData(object);
    }

    // -------------- private functions

    public static <T> RestResult build() {
        return new RestResult();
    }

    public static <T> RestResult success(T t) {
        RestResult result = success();
        result.setData(t);
        return result;
    }

    public static <T> RestResult success() {
        RestResult result = new RestResult();
        result.setErrorcode(SUCCESS_CODE);
        result.setMessage(SUCCESS_MSG);
        result.setData(new HashMap(0));
        return result;
    }

    public static <T> RestResult serverError() {
        RestResult result = new RestResult();
        result.setErrorcode(SERVICE_UNAVAILABLE_CODE);
        result.setMessage(SERVICE_UNAVAILABLE);
        result.setData(new HashMap());
        return result;
    }

    public static RestResult fail(String responseCode, String responseMsg) {
        RestResult result = new RestResult(responseCode, responseMsg);
        return result;
    }

    public static RestResult fail(ResponseCode responseCode) {
        RestResult result = new RestResult(responseCode);
        return result;
    }

    public static RestResult error(String responseMsg) {
        RestResult result = new RestResult();
        result.setErrorcode(SERVICE_ERROR_CODE);
        result.setMessage(responseMsg);
        result.setData(new HashMap());
        return result;
    }

    // ------------- getter/setters

    public static RestResult<String> create(String code, String message, Object token) {
        return RestResult.build().code(code).msg(message).data(token);
    }

    public String getErrorcode() {
        return errorcode;
    }

    public void setErrorcode(String errorcode) {
        this.errorcode = errorcode;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public RestResult code(String code) {
        this.setErrorcode(code);
        return this;
    }


    public RestResult msg(String msg) {
        this.setMessage(msg);
        return this;
    }

    public RestResult data(T payload) {
        this.setData(payload);
        return this;
    }

}
