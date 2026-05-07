package com.dtsp.monitor.server.task.response;

import lombok.Data;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/12/29 下午1:07
 * @Version 1.0
 */
@Data
public class TrainCoachBaseResponse<T> {

    private Integer code;

    private String message;

    private T data;

    private Boolean success;

    private Boolean isCache;

    private Integer success_BMD;

}
