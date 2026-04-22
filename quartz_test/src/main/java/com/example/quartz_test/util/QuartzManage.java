package com.example.quartz_test.util;

import com.example.quartz_test.domain.QuartzJob;
import lombok.extern.slf4j.Slf4j;
import org.quartz.impl.triggers.CronTriggerImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.Trigger;
import org.springframework.stereotype.Component;

import java.util.Date;

import static org.quartz.TriggerBuilder.newTrigger;

/**
 * @author jxy
 * @date 2021/6/23
 * @Description 任务管理器
 */
@Component
@Slf4j
public class QuartzManage {
    private static final String JOB_NAME = "TASK_";

    @Autowired
    private Scheduler scheduler;

    public void addJob(QuartzJob quartzJob){
        try {
            //构建job信息   ExecutionJob ->需要执行的任务类
            JobDetail jobDetail = JobBuilder.newJob(ExecutionJob.class)
                    .withIdentity(JOB_NAME + quartzJob.getId())
                    .build();

            //通过触发器名和cron 表达式创建 Trigger
            Trigger cronTrigger = newTrigger()
                    .withIdentity(JOB_NAME + quartzJob.getId())
                    .startNow()
                    .withSchedule(CronScheduleBuilder.cronSchedule(quartzJob.getCronExpression()))
                    .build();

            /**
             * 哎，这步很重要额，把要执行的任务给以键值对形式保存在cronTigger自带的map集合中，
             * 在Excution类中调用QuartzJob quartzJob = (QuartzJob) context.getMergedJobDataMap().get(QuartzJob.JOB_KEY);
             * 方法获取对应的任务，我TM直呼内行，学不动
             */
            cronTrigger.getJobDataMap().put(QuartzJob.JOB_KEY,quartzJob);

            //重置启动时间
            ((CronTriggerImpl)cronTrigger).setStartTime(new Date());

            //执行定时任务，调用Execution 中的executeInternal方法
            scheduler.scheduleJob(jobDetail,cronTrigger);

            //暂停任务
            if (quartzJob.getIsPause()){
                pauseJob(quartzJob);
            }
        } catch (SchedulerException e) {
            e.printStackTrace();
        }
    }

    public void pauseJob(QuartzJob quartzJob){
        try {
            JobKey jobKey = JobKey.jobKey(JOB_NAME + quartzJob.getId());
            scheduler.pauseJob(jobKey);
        } catch (SchedulerException e) {
            e.printStackTrace();
        }
    }
}
