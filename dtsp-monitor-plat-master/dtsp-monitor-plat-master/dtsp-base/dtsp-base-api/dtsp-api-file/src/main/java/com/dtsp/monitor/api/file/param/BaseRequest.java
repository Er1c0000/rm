package com.dtsp.monitor.api.file.param;

import lombok.Data;

import java.io.Serializable;

@Data
public class BaseRequest implements Serializable {
    private String schoolcode;  //校区
    private String accessToken;

}
