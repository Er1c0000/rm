package com.dtsp.monitor.base.common.exception;

import com.dtsp.monitor.server.web.common.response.RestResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.SQLSyntaxErrorException;
import java.util.List;

/**
* @ProjectName:
* @Description: TODO    全局异常处理器
* @Author: mlx99
* @Date: 2022/4/7 17:50
* @version v1.0
*/
@Slf4j
@RestControllerAdvice
public class WebGlobalExceptionHandler
{

    /**
     * 拦截未知的运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public RestResult notFount(RuntimeException e)
    {
        e.printStackTrace();
        log.error("运行时异常：{}", e.getMessage());
        return RestResult.error("运行时异常,请联系管理员");
    }



    /**
     * 系统异常
     */
    @ExceptionHandler(Exception.class)
    public RestResult handleException(Exception e)
    {
        log.error(e.getMessage(), e);
        return RestResult.error("服务器错误，请联系管理员");
    }

    /**
     * 系统异常
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public RestResult httpMessageNotReadableException(HttpMessageNotReadableException e)
    {
        log.error(e.getMessage(), e);
        return RestResult.error("请求参数对象异常");
    }

    /**
     * 业务异常
     * @param e
     * @return
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public RestResult httpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e)
    {
        return RestResult.error("不支持"+ e.getMethod() +"请求方式");
    }



    /**
     * SQL异常
     * @param e
     * @return
     */
    @ExceptionHandler(SQLException.class)
    public RestResult handleSQLException(SQLException e)
    {
        log.error("sql执行异常:{}", e);
        return RestResult.serverError();
    }

    /**
     * SQL异常
     * @param e
     * @return
     */
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public RestResult handleSQLIntegrityConstraintViolationException(SQLIntegrityConstraintViolationException e)
    {
        log.error("sql执行异常:{}", e);
        return RestResult.serverError();
    }

    /**
     * SQL异常
     * @param e
     * @return
     */
    @ExceptionHandler(SQLSyntaxErrorException.class)
    public RestResult handleSQLSyntaxErrorException(SQLSyntaxErrorException e)
    {
        log.error("sql执行异常:{}", e);
        return RestResult.serverError();
    }

    /**
     * 参数校验异常
     * @param e
     * @return
     */
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public RestResult methodArgumentNotValidException(MethodArgumentNotValidException e)
    {
        BindingResult bindingResult = e.getBindingResult();
        List<FieldError> fieldErrors = bindingResult.getFieldErrors();
        String errorMessage = fieldErrors.stream()
                .findFirst()
                .map(m->"["+m.getField() + "]" +m.getDefaultMessage())
                .orElse("Invalid request");
        log.error("参数校验异常:{}", e);
        return RestResult.error(errorMessage);
    }


}
