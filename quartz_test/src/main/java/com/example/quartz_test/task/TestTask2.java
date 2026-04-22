package com.example.quartz_test.task;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/**
 * @author jxy
 * @date 2021/6/23
 * @Description
 */
@Component
@Slf4j
public class TestTask2 {

    public void test1(){
        System.out.println("-----执行定时任务2的test1方法------");
    }

    public void test2(){
        System.out.println("-----执行定时任务2的test2方法------");
    }
}
