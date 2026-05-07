package com.dtsp.monitor.server.task.resquest;

import lombok.Data;

import java.util.List;

/**
 * @Description TODO    教练员年度再教育接口
 * @Author mlx99
 * @Date 2024/12/29 上午10:45
 * @Version 1.0
 */
@Data
public class TrainCoachEducateRequest {

    private List<Integer> card_info;

    private TrainCoachBaseRequest ver;

    private Integer pageIndex = 1;

    private Integer pageSize = 1000;


}
