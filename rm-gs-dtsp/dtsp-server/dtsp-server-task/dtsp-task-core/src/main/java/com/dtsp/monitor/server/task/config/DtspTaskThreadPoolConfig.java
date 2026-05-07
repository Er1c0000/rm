package com.dtsp.monitor.server.task.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * 线程池配置
 *
 * @author mlx99
 **/
@Configuration
@EnableAsync(proxyTargetClass = true)
public class DtspTaskThreadPoolConfig
{
    // 核心线程池大小
    private int corePoolSize = 8;

    // 最大可创建的线程数
    private int maxPoolSize = 500;

    // 队列最大长度
    private int queueCapacity = 1000;

    // 线程池维护线程所允许的空闲时间
    private int keepAliveSeconds = 500;

    @Bean(name = "dtspThreadPoolTaskExecutor")
    public Executor dtspThreadPoolTaskExecutor()
    {
        ThreadPoolTaskScheduler executor = new ThreadPoolTaskScheduler();
        executor.setPoolSize(corePoolSize);
        executor.setThreadNamePrefix("dtsp-scheduled-task-");
        // 线程池对拒绝任务(无线程可用)的处理策略
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        return executor;
    }

}
