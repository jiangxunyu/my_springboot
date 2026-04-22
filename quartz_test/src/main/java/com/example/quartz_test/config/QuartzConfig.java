package com.example.quartz_test.config;

import org.quartz.Scheduler;
import org.springframework.beans.factory.config.AutowireCapableBeanFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.quartz.AdaptableJobFactory;
import org.springframework.scheduling.quartz.SchedulerFactoryBean;
import org.springframework.stereotype.Component;

/**
 * @author jxy
 * @date 2021/6/22
 * @Description
 */
@Configuration
public class QuartzConfig {

    /**
     * 这里有点操蛋的问题是，一直找不到AdaptableJobFactory这个依赖包
     * 找了好久才发现是
     * <dependency>
     *    <groupId>org.springframework</groupId>
     *    <artifactId>spring-context-support</artifactId>
     * </dependency>
     * 这个依赖包，无语
     *
     * 这里解决Job中注入Spring Bean为null的问题
     *
     * 突然发现这里的QuartzJobFactory是自己定义的一个类，我裂开了，为什么这么简单的东西都没看出来？
     */
    @Component("quartzJobFactory")
    public static class QuartzJobFactory extends AdaptableJobFactory{
        private final AutowireCapableBeanFactory capableBeanFactory;

        public QuartzJobFactory(AutowireCapableBeanFactory capableBeanFactory) {
            this.capableBeanFactory = capableBeanFactory;
        }

    }

    /**
     * 注入scheduler到spring
     * @param quartzJobFactory
     * @return
     */
    @Bean(name = "scheduler")
    public Scheduler scheduler(QuartzJobFactory quartzJobFactory) throws Exception {
        SchedulerFactoryBean factoryBean = new SchedulerFactoryBean();
        factoryBean.setJobFactory(quartzJobFactory);
        factoryBean.afterPropertiesSet();
        Scheduler scheduler = factoryBean.getScheduler();
        scheduler.start();
        return scheduler;
    }
}
