package com.dtsp.monitor.base.file.request;

import lombok.Data;

import java.io.Serializable;

@Data
public class BaseRequest implements Serializable {
    private String schoolcode;  //校区
    private String accessToken;

}
