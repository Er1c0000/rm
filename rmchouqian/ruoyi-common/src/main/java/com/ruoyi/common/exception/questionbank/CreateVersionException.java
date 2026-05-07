package com.ruoyi.common.exception.questionbank;

public class CreateVersionException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    protected final String message;

    public CreateVersionException(String message) {
        this.message = message;
    }

    @Override
    public String getMessage()
    {
        return message;
    }
}
