package com.dtsp.monitor.server.web.common.utils;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.*;

/**
 * 重写JDK的Executors
 */
public class ExecutorsUtils {


    /**
     * 最大线程数等于核心线程数，链表阻塞队列大小为100，
     * keepAliveTime为0
     *
     * @param coreThreads 核心线程数
     * @return
     */
    public static ExecutorService newFixedThreadPool(int coreThreads) {
        return newFixedThreadPool(coreThreads, coreThreads);
    }

    /**
     * 链表阻塞队列大小为100，keepAliveTime为0
     *
     * @param coreThreads 核心线程数
     * @param maxThreads  最大线程数
     * @return
     */
    public static ExecutorService newFixedThreadPool(int coreThreads, int maxThreads) {
        return newFixedThreadPool(coreThreads, maxThreads,
                0L, TimeUnit.MILLISECONDS,
                new LinkedBlockingQueue<Runnable>(100));
    }


    /**
     * @param coreThreads   核心线程数
     * @param maxThreads    最大线程数
     * @param keepAliveTime
     * @param unit
     * @param workQueue
     * @return
     */
    public static ExecutorService newFixedThreadPool(int coreThreads, int maxThreads, long keepAliveTime,
                                                     TimeUnit unit, BlockingQueue<Runnable> workQueue) {
        return new ThreadPoolExecutor(coreThreads, maxThreads, keepAliveTime, unit, workQueue);
    }


    /**
     * @param coreThreads
     * @param maxThreads
     * @param keepAliveTime
     * @param unit
     * @param workQueue
     * @param threadFactory
     * @param handler
     * @return
     */
    public static ExecutorService newFixedThreadPool(int coreThreads, int maxThreads, long keepAliveTime,
                                                     TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory,
                                                     RejectedExecutionHandler handler) {
        return new ThreadPoolExecutor(coreThreads, maxThreads, keepAliveTime, unit, workQueue, threadFactory, handler);
    }


    /**
     * 创建单个线程核心线程数和最大线程数都为1，
     * keepAliveTime为0
     * 阻塞链接队列大小为100
     *
     * @return
     */
    public static ExecutorService newSingleThreadExecutor() {
        return new FinalizableDelegatedExecutorService
                (newSingleThreadExecutor(0L, TimeUnit.MILLISECONDS,
                        new LinkedBlockingQueue<Runnable>(100)));
    }

    /**
     * @param workQueue
     * @return
     */
    public static ExecutorService newSingleThreadExecutor(BlockingQueue<Runnable> workQueue) {
        return new FinalizableDelegatedExecutorService
                (newSingleThreadExecutor(0L, TimeUnit.MILLISECONDS,
                        workQueue));
    }

    /**
     * @param keepAliveTime
     * @param unit
     * @param workQueue
     * @return
     */
    public static ExecutorService newSingleThreadExecutor(long keepAliveTime,
                                                          TimeUnit unit, BlockingQueue<Runnable> workQueue) {
        return new FinalizableDelegatedExecutorService
                (new ThreadPoolExecutor(1, 1,
                        keepAliveTime, unit,
                        workQueue));
    }


    /**
     * @param corePoolSize
     * @param maximumPoolSize
     * @param keepAliveTime
     * @param unit
     * @param workQueue
     * @param threadFactory
     * @param handler
     * @return
     */
    public static ExecutorService newSingleThreadExecutor(int corePoolSize, int maximumPoolSize, long keepAliveTime,
                                                          TimeUnit unit, BlockingQueue<Runnable> workQueue, ThreadFactory threadFactory,
                                                          RejectedExecutionHandler handler) {
        return new FinalizableDelegatedExecutorService
                (new ThreadPoolExecutor(corePoolSize, maximumPoolSize,
                        keepAliveTime, unit, workQueue, threadFactory, handler));
    }

    /**
     * 缓存线程池
     * 核心线程数0
     * 最大线程数1000
     * keepAliveTime 60s
     * 同步队列
     *
     * @return
     */
    public static ExecutorService newCachedThreadPool() {
        return newCachedThreadPool(1000,
                60L, TimeUnit.SECONDS);
    }

    /**
     * @param maximumPoolSize
     * @param keepAliveTime
     * @param unit
     * @return
     */
    public static ExecutorService newCachedThreadPool(int maximumPoolSize, long keepAliveTime, TimeUnit unit) {
        return new ThreadPoolExecutor(0, maximumPoolSize,
                keepAliveTime, unit,
                new SynchronousQueue<Runnable>());
    }

    /**
     * A wrapper class that exposes only the ExecutorService methods
     * of an ExecutorService implementation.
     */
    static class DelegatedExecutorService extends AbstractExecutorService {
        private final ExecutorService e;

        DelegatedExecutorService(ExecutorService executor) {
            e = executor;
        }

        public void execute(Runnable command) {
            e.execute(command);
        }

        public void shutdown() {
            e.shutdown();
        }

        public List<Runnable> shutdownNow() {
            return e.shutdownNow();
        }

        public boolean isShutdown() {
            return e.isShutdown();
        }

        public boolean isTerminated() {
            return e.isTerminated();
        }

        public boolean awaitTermination(long timeout, TimeUnit unit)
                throws InterruptedException {
            return e.awaitTermination(timeout, unit);
        }

        public Future<?> submit(Runnable task) {
            return e.submit(task);
        }

        public <T> Future<T> submit(Callable<T> task) {
            return e.submit(task);
        }

        public <T> Future<T> submit(Runnable task, T result) {
            return e.submit(task, result);
        }

        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks)
                throws InterruptedException {
            return e.invokeAll(tasks);
        }

        public <T> List<Future<T>> invokeAll(Collection<? extends Callable<T>> tasks,
                                             long timeout, TimeUnit unit)
                throws InterruptedException {
            return e.invokeAll(tasks, timeout, unit);
        }

        public <T> T invokeAny(Collection<? extends Callable<T>> tasks)
                throws InterruptedException, ExecutionException {
            return e.invokeAny(tasks);
        }

        public <T> T invokeAny(Collection<? extends Callable<T>> tasks,
                               long timeout, TimeUnit unit)
                throws InterruptedException, ExecutionException, TimeoutException {
            return e.invokeAny(tasks, timeout, unit);
        }
    }

    static class FinalizableDelegatedExecutorService
            extends DelegatedExecutorService {
        FinalizableDelegatedExecutorService(ExecutorService executor) {
            super(executor);
        }

        protected void finalize() {
            super.shutdown();
        }
    }


    /**
     * Cannot instantiate.
     */
    private ExecutorsUtils() {
    }
}
