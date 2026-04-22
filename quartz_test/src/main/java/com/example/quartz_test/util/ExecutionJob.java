package com.example.quartz_test.util;

import com.example.quartz_test.domain.QuartzJob;
import com.example.quartz_test.domain.QuartzLog;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Async;
import org.springframework.scheduling.quartz.QuartzJobBean;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/**
 * @author jxy
 * @date 2021/6/23
 * @Description
 */
@Async
public class ExecutionJob extends QuartzJobBean {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

    private final static ThreadPoolExecutor EXECUTOR = new ThreadPoolExecutor(10, 10, 60L, TimeUnit.SECONDS,new ArrayBlockingQueue(10));

    /**
     * JobBuilder.newJob(ExecutionJob.class)
     *                 .withIdentity(JOB_NAME + quartzJob.getId())
     *                 .build();
     * 通过jobBuilder指定要执行的任务，启动任务执行下面方法
     * 需要继承Job类，这里继承了QuartzJobBean，而QuartzJobBean又实现了Job类
     * 启动任务是通过反射的方式获取对象，通过invoke方法执行类中的方法
     *
     * @param context
     * @throws JobExecutionException
     */
    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        //在quartzManage中通过cronTrigger.getJobDataMap().put(QuartzJob.JOB_KEY,quartzJob);方法保存要执行的job对象
        QuartzJob quartzJob = (QuartzJob) context.getMergedJobDataMap().get(QuartzJob.JOB_KEY);
        //获取 spring bean
//        QuartzLogDao quartzLogDao = SpringContextHolder.getBean(QuartzLogDao.class);
//        QuartzJobService quartzJobService = SpringContextHolder.getBean(QuartzJobService.class);

        QuartzLog log = new QuartzLog();
        log.setJobName(quartzJob.getJobName());
        log.setBeanName(quartzJob.getBeanName());
        log.setMethodName(quartzJob.getMethodName());
        log.setParams(quartzJob.getParams());
        long startTime = System.currentTimeMillis();
        log.setCronExpression(quartzJob.getCronExpression());
        try {
            // 执行任务
            logger.info("任务准备执行，任务名称：{}", quartzJob.getJobName());
            QuartzRunnable task = new QuartzRunnable(quartzJob.getBeanName(), quartzJob.getMethodName(), quartzJob.getParams());
            Future future = EXECUTOR.submit(task);
            future.get();
            long times = System.currentTimeMillis() - startTime;
            log.setTime(times);
            // 任务状态
            log.setIsSuccess(true);
            logger.info("任务执行完毕，任务名称：{} 总共耗时：{} 毫秒", quartzJob.getJobName(), times);
        } catch (Exception e) {
            logger.error("任务执行失败，任务名称：{}" + quartzJob.getJobName(), e);
            long times = System.currentTimeMillis() - startTime;
            log.setTime(times);
            // 任务状态 0：成功 1：失败
            log.setIsSuccess(false);
            quartzJob.setIsPause(false);
            //更新状态
//            quartzJobService.updateIsPause(quartzJob);
            e.printStackTrace();
        } finally {
//            quartzLogDao.insert(log);
        }
    }
}
