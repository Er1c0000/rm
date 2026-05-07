package com.dtsp.monitor.base.redis.utils;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.data.redis.core.script.RedisScript;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.Collections;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/**
* @ProjectName: sh-base-redis
* @Description: redis锁工具类
* @Author: mlx99
* @Date: 2022/3/4 11:42
* @version v1.0
*/
@Component
public class RedisLockUtils {

    @Autowired
    private RedisTemplate redisTemplate;

    public static RedisTemplate staticRedisTemplate;

    // 项目启动时把redisUtil交给静态的staticRedisUtil
    @PostConstruct
    public void init() {
        staticRedisTemplate = this.redisTemplate;
    }

    private static final Long SUCCESS = 1L;

    /**
     * 加锁，自旋重试三次
     *
     * @param lockKey
     * @param value
     * @param expireTime：单位-秒
     * @return
     */
    public static boolean lock(String lockKey, String value, Integer expireTime) {
        boolean locked = false;
        int tryCount = 3;
        while (!locked && tryCount > 0) {
            locked = staticRedisTemplate.opsForValue().setIfAbsent(lockKey, value, expireTime, TimeUnit.SECONDS);
            tryCount--;
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return locked;
    }

    /**
     * 非原子解锁，可能解别人锁，不安全
     *
     * @param lockKey
     * @param value
     * @return
     */
    public static boolean unlock(String lockKey, String value) {
        if (lockKey == null || value == null) {
            return false;
        }
        boolean releaseLock = false;
        String requestId = (String) staticRedisTemplate.opsForValue().get(lockKey);
        if (value.equals(requestId)) {
            releaseLock = staticRedisTemplate.delete(lockKey);
        }
        return releaseLock;
    }

    /**
     * 获取锁
     * @param lockKey
     * @param value
     * @param expireTime：单位-秒
     * @return
     */
    public static boolean lockLua(String lockKey, String value, Integer expireTime){
        boolean ret = false;
        try{
            String script = "if redis.call('setNx',KEYS[1],ARGV[1]) == 1 then if redis.call('get',KEYS[1])==ARGV[1] then return redis.call('expire',KEYS[1],ARGV[2]) else return 0 end else return 0 end";

            RedisScript<Long> redisScript = new DefaultRedisScript<>(script, Long.class);
            Object result = staticRedisTemplate.execute(redisScript, Collections.singletonList(lockKey),value,expireTime);
            if(SUCCESS.equals(result)){
                return true;
            }

        }catch(Exception e){
            throw new RuntimeException("redis lockLua error："+e.toString());
        }
        return ret;
    }


    /**
     * 重试获取锁
     * @param lockKey
     * @param value
     * @return
     */
    public static boolean tryLockLua(String lockKey, String value){
        return tryLockLua(lockKey,value,20*60, 100);
    }

    /**
     * 重试获取锁
     * @param lockKey
     * @param value
     * @param expireTime
     * @param tryCount
     * @return
     */
    public static boolean tryLockLua(String lockKey, String value, Integer expireTime, Integer tryCount){
        Integer count = 0;
        boolean lock = false;
        while (!lock && count < tryCount) {
            if (RedisLockUtils.lockLua(lockKey,value,expireTime)){
                System.out.println("获取锁成功:"+lockKey);
                lock = true;
            }else{
                count ++;
                try {
                    Thread.sleep(10*1000);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("重试获取锁:"+lockKey+" 次数:" + count);
            }
        }

        return lock;
    }

    /**
     * 重试获取锁
     * @param lockKey
     * @param value
     * @param expireTime
     * @param waitTime 等待时间，单位秒
     * @param tryCount
     * @return
     */
    public static boolean tryLockLua(String lockKey, String value, Integer expireTime,Integer waitTime, Integer tryCount){
        Integer count = 0;
        boolean lock = false;
        while (!lock && count < tryCount) {
            if (RedisLockUtils.lockLua(lockKey,value,expireTime)){
                System.out.println("获取锁成功:"+lockKey);
                lock = true;
            }else{
                count ++;
                try {
                    if (Objects.nonNull(waitTime) && waitTime > 0) {
                        Thread.sleep(waitTime * 1000);
                    }
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
                System.out.println("重试获取锁:"+lockKey+" 次数:" + count);
            }
        }

        return lock;
    }

    /**
     * 释放锁
     * @param lockKey
     * @param value
     * @return
     */
    public static boolean unlockLua(String lockKey, String value){

        String script = "if redis.call('get', KEYS[1]) == ARGV[1] then return redis.call('del', KEYS[1]) else return 0 end";

        RedisScript<Long> redisScript = new DefaultRedisScript<>(script, Long.class);

        Object result = staticRedisTemplate.execute(redisScript, Collections.singletonList(lockKey),value);
        if(SUCCESS.equals(result)) {
            return true;
        }

        return false;
    }

}

