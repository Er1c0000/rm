package com.dtsp.monitor.base.file.request;

import lombok.Data;

import java.io.Serializable;

/**
 * @version v1.0
 * @ClassName: FileUploadRequest
 * @Description: TODO
 * @Author: mlx99
 * @Date: 2022/4/28 15:19
 */

@Data
public class FileUploadRequest extends BaseRequest implements Serializable {

    /**
    * 是否修改文件名称
    */
    private String updateName;

    /**
    * 文件目录名称    支持多级目录：/file/data/
    */
    private String fileOfName;

    /**
    * 是否上传微信：0-不传，1-上传微信
    */
    private int flag;

}
