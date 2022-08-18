package com.eighttree.bklogs.redis.service;

/**
 * redis操作
 *
 * @author Eighttree
 **/
public interface RedisService<T> {
    /**
     * 添加String属性
     *
     * @param key   键
     * @param value 值
     */
    void set(String key, T value);
}

