package com.dtsp.monitor.server.task.common.request;

import lombok.Data;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/9/26 上午9:07
 * @Version 1.0
 */
@Data
public class SubjectGradesRequest {
    /**
     * 开始时间	13位时间戳
     */
    private Long statrtime = 0L;
    /**
     * 结束时间	13位时间戳
     */
    private Long endtime = System.currentTimeMillis()/1000;
    /**
     * 页索引
     */
    private Integer pageindex = 1;
    /**
     * 分页页数
     */
    private Integer pagesize = 500;
}
