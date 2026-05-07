package com.ruoyi.common.exception.questionbank;

public class CreateCategoryException extends RuntimeException{
    private static final long serialVersionUID = 1L;

    protected final String message;

    public CreateCategoryException(String message)
    {
        this.message = message;
    }

    @Override
    public String getMessage()
    {
        return message;
    }
}
