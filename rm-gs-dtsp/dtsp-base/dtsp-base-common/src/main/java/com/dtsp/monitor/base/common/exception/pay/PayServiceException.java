package com.dtsp.monitor.base.common.exception.pay;

/**
* @ProjectName: 支付业务异常
* @Description: TODO
* @Author: mlx99
* @Date: 2023/3/16 9:10
* @version v1.0
*/
public final class PayServiceException extends RuntimeException
{
    private static final long serialVersionUID = 1L;

    /**
     * 错误提示
     */
    private String code;

    /**
     * 错误提示
     */
    private String message;

    /**
     * 错误明细，内部调试错误
     *
     */
    private String detailMessage;

    /**
     * 空构造方法，避免反序列化问题
     */
    public PayServiceException()
    {
    }

    public PayServiceException(String message)
    {
        this.message = message;
    }

    public PayServiceException(String code, String message)
    {
        this.code = code;
        this.message = message;
    }

    public String getDetailMessage()
    {
        return detailMessage;
    }

    public PayServiceException setDetailMessage(String detailMessage)
    {
        this.detailMessage = detailMessage;
        return this;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public String getMessage()
    {
        return message;
    }

    public PayServiceException setMessage(String message)
    {
        this.message = message;
        return this;
    }
    public PayServiceException setMessage(String code, String message)
    {
        this.code = code;
        this.message = message;
        return this;
    }
}