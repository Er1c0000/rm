package com.dtsp.monitor.base.common.utils;


import com.dtsp.monitor.base.common.vo.Result;
import com.dtsp.monitor.base.common.enums.BaseRes;

/**
* @ClassName: ResultUtil
* @Description: 基础返回类
* @Author: mlx99
* @Date: 2022/3/4 11:25
* @version v1.0
*/
public class ResultUtil<T> {

    private Result<T> result;

    public ResultUtil() {
        result = new Result<T>();
        result.setSuccess(true);
        result.setMessage("success");
        this.result.setErrorcode(BaseRes.BASE_SESSION.getCode());
    }

    public Result<T> setData(T t) {
        this.result.setResult(t);
        this.result.setErrorcode(BaseRes.BASE_SESSION.getCode());
        return this.result;
    }

    public Result<T> setSuccessMsg(String msg) {
        this.result.setSuccess(true);
        this.result.setMessage(msg);
        this.result.setErrorcode(BaseRes.BASE_SESSION.getCode());
        this.result.setResult(null);
        return this.result;
    }

    public Result<T> setData(T t, String msg) {
        this.result.setResult(t);
        this.result.setErrorcode(BaseRes.BASE_SESSION.getCode());
        this.result.setMessage(msg);
        return this.result;
    }

    public Result<T> setErrorMsg(String msg) {
        this.result.setSuccess(false);
        this.result.setMessage(msg);
        this.result.setErrorcode(BaseRes.BASE_INTERNAL_ABNORMAL.getCode());
        return this.result;
    }

    public Result<T> setBaseRes(BaseRes baseRes) {
        this.result.setSuccess(false);
        this.result.setMessage(baseRes.getMsg());
        this.result.setErrorcode(baseRes.getCode());
        return this.result;
    }


    public Result<T> setErrorMsg(String code, String msg) {
        this.result.setSuccess(false);
        this.result.setMessage(msg);
        this.result.setErrorcode(code);
        return this.result;
    }

    public Result<T> setErrorMsgResult(String code, String msg,T t) {
        this.result.setResult(t);
        this.result.setSuccess(false);
        this.result.setMessage(msg);
        this.result.setErrorcode(code);
        return this.result;
    }

    public Result<T> setData(T t, String code, String msg) {
        this.result.setResult(t);
        this.result.setErrorcode(code);
        this.result.setMessage(msg);
        return this.result;
    }

    public static <T> Result<T> data(T t) {
        return new ResultUtil<T>().setData(t);
    }

    public static <T> Result<T> data(String code, String msg, T t) {
        return new ResultUtil<T>().setData(t, code, msg);
    }

    public static <T> Result<T> data(T t, String msg) {
        return new ResultUtil<T>().setData(t, msg);
    }

    public static <T> Result<T> success(String msg) {
        return new ResultUtil<T>().setSuccessMsg(msg);
    }

    public static <T> Result<T> error(String msg) {
        return new ResultUtil<T>().setErrorMsg(msg);
    }

    public static <T> Result<T> error(String code, String msg) {
        return new ResultUtil<T>().setErrorMsg(code, msg);
    }

    public static <T> Result<T> errorResult(String code, String msg,T t) {
        return new ResultUtil<T>().setErrorMsgResult(code, msg,t);
    }
}
