package com.dtsp.monitor.base.file.request;

import lombok.Data;

import java.io.Serializable;

/**
 * 文件上传请求类
 */
@Data
public class SynchronousRequest extends BaseRequest implements Serializable {

    /**
    * 证件照路径
    */
    private String idfilepath;
    /**
     * 人脸支付照路径
     */
    private String facefilepath;


}
