package com.dtsp.monitor.socket.core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

/**
 * @version v1.0
 * @ClassName: ThreadPoolConfig
 * @Description: TODO
 * @Author: mlx99
 * @Date: 2023/2/27 12:18
 */

@Component
@EnableAsync
public class SocketPoolConfig {

    @Bean("shThreadPool")
    public Executor threadPoolTaskExecutor() {
        ThreadPoolTaskExecutor threadPoolTaskExecutor = new ThreadPoolTaskExecutor();
        // 设置核心线程数
        threadPoolTaskExecutor.setCorePoolSize(8);
        // 设置最大线程数
        threadPoolTaskExecutor.setMaxPoolSize(5000);
        // 设置工作队列大小
        threadPoolTaskExecutor.setQueueCapacity(5000);
        // 设置线程名称前缀
        threadPoolTaskExecutor.setThreadNamePrefix("sh-threadPoolTaskExecutor-->");
        // 设置拒绝策略.当工作队列已满,线程数为最大线程数的时候,接收新任务抛出RejectedExecutionException异常
        threadPoolTaskExecutor.setRejectedExecutionHandler(new ThreadPoolExecutor.AbortPolicy());
        // 初始化线程池
        threadPoolTaskExecutor.initialize();
        return threadPoolTaskExecutor;
    }
}
