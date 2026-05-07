package com.dtsp.monitor.server.web.tocc.response;

import lombok.Data;

import java.util.List;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/12/24 下午5:13
 * @Version 1.0
 */
@Data
public class ToccDataResponse<T> {
    private long total;
    private long size;
    private long current;
    private long pages;
    private List<T> results;
}
