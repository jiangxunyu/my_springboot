package com.jxy.my_springboot_project.test;

import java.util.concurrent.*;
import java.util.concurrent.locks.ReentrantLock;

public class StockNumSale {
    private int stockNum;

    public StockNumSale(int stockNum){
        this.stockNum = stockNum;
    }

    /**
     * 售票
     * @param num
     * @return
     */
    private boolean lockStock(int num){
        synchronized (this){
            if (!isStockEnough()){
                return false;
            }
            for (int i = 0; i < num; i++) {
                stockNum --;
            }
            return true;
        }
    }

    private boolean isStockEnough(){
        return stockNum > 0;
    }

    /**
     * 出票
     */
    public void printStockNum(){
        if (this.stockNum < 0){
            System.out.println("库存不足：" + this.stockNum);
        }
    }

    /**
     * 批量售票
     * @param threadNum
     * @param stockNum
     */
    public static void batchTest(int threadNum,int stockNum){
        CountDownLatch begin = new CountDownLatch(1);
        CountDownLatch end = new CountDownLatch(threadNum);
        StockNumSale stockNumSale = new StockNumSale(stockNum);
        for (int i = 0; i < threadNum; i++) {
            Thread t = new Thread(new Runnable() {
                @Override
                public void run() {
                    try {
                        begin.await();
                        stockNumSale.lockStock(100);
                        end.countDown();
                    }catch (Exception e){
                        e.printStackTrace();
                    }
                }
            });
            t.start();
        }
        try {
            begin.countDown();
            end.await();
            stockNumSale.printStockNum();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    public void tryLockMethod(){
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(
                1,
                1,
                1,
                TimeUnit.SECONDS, new ArrayBlockingQueue<>(1000));
        threadPoolExecutor.execute(new Runnable() {
            @Override
            public void run() {

            }
        });
        Future<?> submit = threadPoolExecutor.submit(new Runnable() {
            @Override
            public void run() {

            }
        });
        ReentrantLock reentrantLock = new ReentrantLock();
        if (reentrantLock.tryLock()){

        }
    }


    public static void main(String[] args) {
        for(int i=0;i<10;i++){
            batchTest(200, 1000);
        }
    }
}






















