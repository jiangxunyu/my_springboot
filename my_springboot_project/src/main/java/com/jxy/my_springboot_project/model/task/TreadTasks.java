package com.jxy.my_springboot_project.model.task;

import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

/**
 * @author jxy
 * @date 2021/8/26
 * @Description
 */
@Component
public class TreadTasks {

    @Async
    public void startMyTreadTask() {
        String name = Thread.currentThread().getName();
        System.out.println("当前执行线程："+name);
    }
    @Async
    public void startMyTreadTask1() {
        String name = Thread.currentThread().getName();
        System.out.println("当前执行线程："+name);
    }
    @Async
    public void startMyTreadTask2() {
        String name = Thread.currentThread().getName();
        System.out.println("当前执行线程："+name);
    }
    @Async
    public void startMyTreadTask3() {
        String name = Thread.currentThread().getName();
        System.out.println("当前执行线程："+name);
    }
    @Async
    public void startMyTreadTask4() {
        String name = Thread.currentThread().getName();
        System.out.println("当前执行线程："+name);
    }

}
