package com.jxy.my_springboot_project;

import com.jxy.my_springboot_project.Bean.UserBean;
import com.jxy.my_springboot_project.config.UserBeanFactory;
import com.jxy.my_springboot_project.service.MailService;
import com.jxy.my_springboot_project.service.SysUserService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

@SpringBootTest
class MySpringbootProjectApplicationTests {

    @Autowired
    private UserBeanFactory userBeanFactory;

    @Autowired
    private MailService mailService;

    @Autowired
    private SysUserService sysUserService;

    @Test
    void contextLoads() throws Exception {
//        ApplicationContext applicationContext = new ClassPathXmlApplicationContext();
//        Object bean = applicationContext.getBean("");
//
//        Class<?> aClass = Class.forName("com.jxy.my_springboot_project.RedissonTest");
//        Object o = aClass.newInstance();

        UserBean userBean = userBeanFactory.getUserBean();
        System.out.println(userBean);
    }

    @org.junit.Test
    public void sendSimpleMail() {
//        mailService.sendSimpleMail("2469193981@qq.com","测试spring boot imail-主题","测试spring boot imail - 内容");
    }

    //synchronized修饰的方法加不加这个都一样
    public volatile int inc = 0;

    public synchronized void increase() {
        inc++;
    }

    ;

//    @Test
//    public void Test1() throws InterruptedException {
//        RedisLock redisLock = new RedisLock();
//        for(int i=0;i<10;i++){
//            new Thread() {
//                public void run() {
//                    for (int j = 0; j < 1000; j++)
//                        increase();
//                }
//
//                ;
//            }.start();
//        };
//
//        Thread.sleep(5000);
//        System.out.println(inc);
//    }

    @Test
    public void test2() {
        sysUserService.register();
    }

    @Test
    public void testAtomicInteger() {
        AtomicInteger atomicInteger = new AtomicInteger(1);
        System.out.println(atomicInteger.addAndGet(1));
        System.out.println(atomicInteger.getAndAdd(1));
        System.out.println(atomicInteger.get());
    }

    @Test
    public void testAtomicBoolean() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(true);
        atomicBoolean.set(false);
        System.out.println(atomicBoolean.get());
    }

}
