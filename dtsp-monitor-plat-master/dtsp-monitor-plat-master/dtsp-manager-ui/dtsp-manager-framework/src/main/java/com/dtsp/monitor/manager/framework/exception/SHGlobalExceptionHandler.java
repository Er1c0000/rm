package com.dtsp.monitor.manager.framework.exception;

import com.dtsp.monitor.base.common.core.domain.R;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.sql.SQLException;
import java.sql.SQLIntegrityConstraintViolationException;
import java.sql.SQLSyntaxErrorException;

/**
* @ProjectName:
* @Description: TODO    全局异常处理器
* @Author: mlx99
* @Date: 2022/4/7 17:50
* @version v1.0
*/
@Slf4j
@RestControllerAdvice
public class SHGlobalExceptionHandler
{

    /**
     * 拦截未知的运行时异常
     */
    @ExceptionHandler(RuntimeException.class)
    public R notFount(RuntimeException e)
    {
        e.printStackTrace();
        log.error("运行时异常：{}", e.getMessage());
        return R.fail("运行时异常,请联系管理员");
    }



    /**
     * 系统异常
     */
    @ExceptionHandler(Exception.class)
    public R handleException(Exception e)
    {
        log.error(e.getMessage(), e);
        return R.fail("服务器错误，请联系管理员");
    }

    /**
     * 系统异常
     */
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public R httpMessageNotReadableException(HttpMessageNotReadableException e)
    {
        log.error(e.getMessage(), e);
        return R.fail("请求参数对象异常");
    }

    /**
     * 业务异常
     * @param e
     * @return
     */
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public R httpRequestMethodNotSupportedException(HttpRequestMethodNotSupportedException e)
    {
        return R.fail("不支持"+ e.getMethod() +"请求方式");
    }



    /**
     * SQL异常
     * @param e
     * @return
     */
    @ExceptionHandler(SQLException.class)
    public R handleSQLException(SQLException e)
    {
        log.error("sql执行异常:{}", e);
        return R.fail("操作异常");
    }

    /**
     * SQL异常
     * @param e
     * @return
     */
    @ExceptionHandler(SQLIntegrityConstraintViolationException.class)
    public R handleSQLIntegrityConstraintViolationException(SQLIntegrityConstraintViolationException e)
    {
        log.error("sql执行异常:{}", e);
        return R.fail("操作异常");
    }

    /**
     * SQL异常
     * @param e
     * @return
     */
    @ExceptionHandler(SQLSyntaxErrorException.class)
    public R handleSQLSyntaxErrorException(SQLSyntaxErrorException e)
    {
        log.error("sql执行异常:{}", e);
        return R.fail("操作异常");
    }

}
