package com.eighttree.bklogs.redis.service;

import java.util.concurrent.TimeUnit;

/**
 * redis操作
 *
 * @author Eighttree
 **/
public interface RedisService<T> {
    /**
     * 设置当前的key以及value值
     *
     * @param key   键
     * @param value 值
     */
    void set(String key, T value);

    /**
     * 设置当前的key以及value值并且设置过期时间
     *
     * @param key     键
     * @param value   值
     * @param timeout 过期时间
     * @param unit    TimeUnit.DAYS //天
     *                TimeUnit.HOURS //小时
     *                TimeUnit.MINUTES //分钟
     *                TimeUnit.SECONDS //秒
     *                TimeUnit.MILLISECONDS //毫秒
     */
    void set(String key, T value, long timeout, TimeUnit unit);

    /**
     * 获取key对应的value
     *
     * @param key 键
     * @return 值
     */
    T get(String key);

    /**
     * 判断是否有key所对应的值
     *
     * @param key 键
     * @return true-有value false-没有value
     */
    Boolean hasKey(String key);

    /**
     * 删除单个key
     * @param key 键
     */
    void delete(String key);
}

