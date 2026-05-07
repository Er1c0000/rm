package com.dtsp.monitor.base.file.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 文件上传请求类
 */
@Data
public class RequestFileRequest extends BaseRequest implements Serializable {

    /**
    * 文件名称
    */
    private String fileName;
    /**
     * 是否上传微信：0-不传，1-上传微信
     */
    private int flag;

}
