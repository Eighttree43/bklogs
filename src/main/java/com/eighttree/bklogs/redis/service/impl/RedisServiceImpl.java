package com.eighttree.bklogs.redis.service.impl;


import com.eighttree.bklogs.redis.service.RedisService;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;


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
}
