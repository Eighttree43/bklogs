package com.eighttree.bklogs.redis.service.impl;


import com.eighttree.bklogs.redis.service.RedisService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.concurrent.TimeUnit;


/**
 * redis操作
 *
 * @author Eighttree
 **/
@Service
public class RedisServiceImpl<T> implements RedisService<T> {
    @Resource
    private RedisTemplate<String, T> redisTemplate;

    @Override
    public void set(String key, T value) {
        this.redisTemplate.opsForValue().set(key, value);
    }

    @Override
    public void set(String key, T value, long timeout, TimeUnit unit) {
        this.redisTemplate.opsForValue().set(key, value, timeout, unit);
    }

    @Override
    public T get(String key) {
        return this.redisTemplate.opsForValue().get(key);
    }

    @Override
    public Boolean hasKey(String key) {
        return this.redisTemplate.hasKey(key);
    }

    @Override
    public void delete(String key) {
        this.redisTemplate.delete(key);
    }
}
