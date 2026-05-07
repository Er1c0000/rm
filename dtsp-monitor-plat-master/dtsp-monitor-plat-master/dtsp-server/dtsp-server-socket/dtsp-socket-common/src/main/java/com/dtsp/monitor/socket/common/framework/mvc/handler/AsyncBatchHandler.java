package com.dtsp.monitor.socket.common.framework.mvc.handler;

import com.dtsp.monitor.socket.common.framework.commons.VirtualList;
import com.dtsp.monitor.socket.common.framework.orm.model.AbstractMessage;
import com.dtsp.monitor.socket.common.framework.session.Session;
import org.apache.commons.lang3.concurrent.BasicThreadFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @Description TODO
 * @Author mlx99
 * @Date 2024/6/28 下午12:04
 * @Version 1.0
 */

public class AsyncBatchHandler extends Handler {
    private static final Logger log = LoggerFactory.getLogger(AsyncBatchHandler.class.getSimpleName());
    private ConcurrentLinkedQueue<AbstractMessage> queue;
    private ThreadPoolExecutor executor;
    private int poolSize;
    private int maxElements;
    private int maxWait;
    private int warningLines;

    public AsyncBatchHandler(Object actionClass, Method actionMethod, String desc, int poolSize, int maxElements, int maxWait) {
        super(actionClass, actionMethod, desc);
        Class<?>[] parameterTypes = actionMethod.getParameterTypes();
        if (parameterTypes.length > 1) {
            throw new RuntimeException("@AsyncBatch方法仅支持一个List参数:" + actionMethod);
        } else if (!parameterTypes[0].isAssignableFrom(List.class)) {
            throw new RuntimeException("@AsyncBatch方法的参数不是List类型:" + actionMethod);
        } else {
            this.poolSize = poolSize;
            this.maxElements = maxElements;
            this.maxWait = maxWait;
            this.warningLines = maxElements * poolSize * 50;
            this.queue = new ConcurrentLinkedQueue();
            this.executor = new ThreadPoolExecutor(this.poolSize, this.poolSize, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(400), (new BasicThreadFactory.Builder()).namingPattern(actionMethod.getName() + "-pool-%d").build());

            for(int i = 0; i < poolSize; ++i) {
                boolean master = i == 0;
                this.executor.execute(() -> {
                    try {
                        this.startInternal(master);
                    } catch (Exception var3) {
                        Exception e = var3;
                        log.error("批处理线程出错", e);
                    }

                });
            }

        }
    }

    public AbstractMessage invoke(AbstractMessage request, Session session) {
        this.queue.offer(request);
        return null;
    }

    public void startInternal(boolean master) {
        AbstractMessage[] array = new AbstractMessage[this.maxElements];
        long logtime = 0L;
        long starttime = 0L;

        while(true) {
            while(true) {
                int i = 0;

                AbstractMessage temp;
                while((temp = (AbstractMessage)this.queue.poll()) != null) {
                    array[i++] = temp;
                    if (i >= this.maxElements) {
                        break;
                    }
                }

                if (i > 0) {
                    starttime = System.currentTimeMillis();

                    try {
                        this.targetMethod.invoke(this.targetObject, new VirtualList(array, i));
                    } catch (Exception var11) {
                        Exception e = var11;
                        log.warn(this.targetMethod.getName(), e);
                    }

                    long time = System.currentTimeMillis() - starttime;
                    if (time > 1000L) {
                        log.warn("批处理耗时:{}ms,共{}条记录", time, i);
                    }
                }

                int size;
                if (i < this.maxElements) {
                    try {
                        for(size = 0; size < i; ++size) {
                            array[size] = null;
                        }

                        Thread.sleep((long)this.maxWait);
                    } catch (InterruptedException var12) {
                    }
                } else if (master && logtime < starttime) {
                    logtime = starttime + 5000L;
                    size = this.queue.size();
                    if (size > this.warningLines) {
                        log.warn("批处理队列繁忙, size:{}", size);
                    }
                }
            }
        }
    }
}