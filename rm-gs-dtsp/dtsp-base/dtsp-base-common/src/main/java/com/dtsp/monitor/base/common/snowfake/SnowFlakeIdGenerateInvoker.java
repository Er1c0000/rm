package com.dtsp.monitor.base.common.snowfake;

import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import java.io.Serializable;

@Component
public class SnowFlakeIdGenerateInvoker implements IdGenerateInvoker {
    @Resource
    private SnowFlakeConfig snowFlakeConfig;
    private SnowFlake snowFlake;

    public SnowFlakeIdGenerateInvoker() {
    }

    @PostConstruct
    public void setUp() {
        long wokerid = this.snowFlakeConfig.getWorkerId();
        long dataCenterId = this.snowFlakeConfig.getDataCenterId();
        this.afterCheck(wokerid, dataCenterId);
        this.snowFlake = new SnowFlake(wokerid, dataCenterId);
    }

    public synchronized Serializable nextId() {
        return this.snowFlake.nextId();
    }

    private void afterCheck(Long workerId, Long dataCenterId) {
        if (workerId == null | dataCenterId == null) {
            throw new RuntimeException("The workerId and dataCenterId was required for SnowFlakeIdGenerateInvoker...");
        }
    }
}