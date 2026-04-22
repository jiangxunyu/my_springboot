package com.jxy.my_springboot_project.test;

import java.util.concurrent.CountDownLatch;

public class CountDownLatchTest {
    public static void test1() throws InterruptedException {
        CountDownLatch countDownLatch = new CountDownLatch(10);

        for (int i = 0; i < 10; i++) {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    System.out.println(Thread.currentThread().getName() + "运行");
                    try {
                        Thread.sleep(1000);
                    }catch (Exception e){
                        e.printStackTrace();
                    }
//                    countDownLatch.countDown();
                }
            }).start();
        }

        System.out.println("等待子线程运行结束");
//        countDownLatch.await();
        System.out.println("子线程运行结束");
    }

    public static void test2(){
        CountDownLatch startCount = new CountDownLatch(1);
        CountDownLatch endCount = new CountDownLatch(4);
        for (int i = 0; i < 4; i++) {
            new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        System.out.println("选手" + Thread.currentThread().getName() + "正在等待裁判发布口令");
                        startCount.await();
                        System.out.println("选手" + Thread.currentThread().getName() + "已接受裁判口令");
//                        Long time = (long) (Math.random() * 10000);
//                        System.out.println(time);
//                        Thread.sleep((long) (time));
                        System.out.println("选手" + Thread.currentThread().getName() + "到达终点");
                        endCount.countDown();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }).start();
        }
        try {
            Thread.sleep((long) (Math.random() * 10000));
            System.out.println("裁判"+Thread.currentThread().getName()+"即将发布口令");
            startCount.countDown();
            System.out.println("裁判"+Thread.currentThread().getName()+"已发送口令，正在等待所有选手到达终点");
            endCount.await();
            System.out.println("所有选手都到达终点");
            System.out.println("裁判"+Thread.currentThread().getName()+"汇总成绩排名");
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) throws InterruptedException {
//        test1();
        test2();
    }
}
