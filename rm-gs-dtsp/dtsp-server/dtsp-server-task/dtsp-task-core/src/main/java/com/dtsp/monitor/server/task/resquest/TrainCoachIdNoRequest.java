package com.dtsp.monitor.server.task.resquest;

import lombok.Data;

/**
 * @Description TODO    获取更新的身份信息
 * @Author mlx99
 * @Date 2024/12/29 上午10:45
 * @Version 1.0
 */
@Data
public class TrainCoachIdNoRequest {

    private String date;

    private String type;

    private TrainCoachBaseRequest ver;


}
