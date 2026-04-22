package com.jxy.my_springboot_project.service.impl;

import com.jxy.my_springboot_project.utils.StringUtils;
import org.redisson.Redisson;
import org.redisson.api.RLock;
import org.redisson.api.RedissonClient;
import org.redisson.config.Config;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.TimeUnit;

@Component
public class RedisLock<V> {
    private static volatile int count = 0;

    @Autowired
    private static RedisTemplate redisTemplate;

    int retry = 0;

    public boolean lock(String key, V v, int expireTime) {

        while (retry < 10) {
            retry++;
            String value = (String) redisTemplate.opsForValue().get(key);

            if (null != value && value.equals(v)) {
                count++;
                return true;
            }

            if (value == null || count <= 0) {
                Boolean result = redisTemplate.opsForValue().setIfAbsent(key, v, expireTime, TimeUnit.MINUTES);
                if (result) {
                    count = 1;
                    return true;
                }
            }
            try {
                TimeUnit.MILLISECONDS.sleep(1000);
            } catch (Exception e) {
                return false;
            }
        }
        return false;
    }

    public boolean unlock(String key, String requestId) {
        String value = (String) redisTemplate.opsForValue().get(key);
        if (StringUtils.isBlank(value)) {
            count = 0;
            return true;
        }
        if (value.equals(requestId)) {
            if (count > 1) {
                count--;
                return true;
            }
            Boolean delete = redisTemplate.delete(key);
            if (delete) {
                count = 0;
            }
            return delete;
        }
        return false;
    }

    public static void main(String[] args) {
        Integer productId = 12;
        RedisLock redisLock = new RedisLock<String>();
        String requestId = UUID.randomUUID().toString();
        boolean lock = redisLock.lock(productId + "", requestId, 1000);
        System.out.println(lock);

        Config config = new Config();
        config.useSingleServer()
                .setAddress("redis://127.0.0.1:6379")
                .setPassword("your_password")
                .setDatabase(0);
        config.setLockWatchdogTimeout(6000);
        RedissonClient redisson = Redisson.create(config);
        RLock rLock = redisson.getLock("lock");

        //不同的config配置或者直接配置@Bean
        RedissonClient redisson1 = Redisson.create(config);
        RedissonClient redisson2 = Redisson.create(config);

        // 2. 创建 RedLock 对象
        RLock lock1 = redisson1.getLock("myLock");
        RLock lock2 = redisson2.getLock("myLock");
//        RedissonRedLock redLock = new RedissonRedLock(lock1, lock2);
    }
}
