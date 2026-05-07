package com.dtsp.monitor.data.system.pub.Vo;

import io.swagger.annotations.ApiModelProperty;


public class ImageResponse {
    @ApiModelProperty(value = "成功上传的文件ID")
    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }
}
