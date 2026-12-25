package com.zzyl;


import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.redis.core.RedisTemplate;

import java.util.concurrent.TimeUnit;

@SpringBootTest
public class RedisTemplateTest {

    @Autowired
    private RedisTemplate <String,String> redisTemplate;

    @Test
    public void test() {
        System.out.println(redisTemplate);
    }

    @Test
    public void testString() {
        redisTemplate.opsForValue().set("name","zhangsan");
        System.out.println(redisTemplate.opsForValue().get("name"));

        //设置带有过期时间的key
        redisTemplate.opsForValue().set("token","123abcn",20, TimeUnit.SECONDS);

        //setnx
        redisTemplate.opsForValue().setIfAbsent("lock","123abc");
        redisTemplate.opsForValue().setIfAbsent("lock","456abc");
    }
}
