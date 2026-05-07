package com.dtsp.monitor.server.web.response;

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
