package com.dtsp.monitor.base.file.request;

import lombok.Data;

@Data
public class CustomerCardRequest extends BaseRequest{

    private String backgroundUrl;

    private String logoUrl;

    private String [] custInfo;

}
