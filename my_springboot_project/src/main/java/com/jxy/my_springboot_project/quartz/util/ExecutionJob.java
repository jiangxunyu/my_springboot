package com.jxy.my_springboot_project.quartz.util;

import com.jxy.my_springboot_project.config.thread.AsyncTaskProperties;
//import com.jxy.my_springboot_project.config.thread.ThreadPoolExecutorUtil;
import com.jxy.my_springboot_project.quartz.dao.QuartzLogDao;
import com.jxy.my_springboot_project.quartz.domain.QuartzJob;
import com.jxy.my_springboot_project.quartz.domain.QuartzLog;
import com.jxy.my_springboot_project.quartz.service.QuartzJobService;
import com.jxy.my_springboot_project.security.utils.SpringContextHolder;
import org.quartz.JobExecutionContext;
import org.quartz.JobExecutionException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.quartz.QuartzJobBean;

/**
 * @author jxy
 * @date 2021/8/31
 * @Description  调用QuartzRunnable执行定时任务
 */
public class ExecutionJob extends QuartzJobBean {

    private Logger logger = LoggerFactory.getLogger(this.getClass());

//    private final static ThreadPoolExecutor EXECUTOR = ThreadPoolExecutorUtil.getPoll();

    AsyncTaskProperties asyncTaskProperties = SpringContextHolder.getBean(AsyncTaskProperties.class);

    /**
     * QuartzJobBean实现了Job顶层接口
     * ExecutionJob属于job类
     * QuartzManage类构建JobDetail传的ExecutionJob类
     * 通过scheduler执行定时任务实际是执行的executeInternal方法
     * 这里通过调用QuartzRunnable执行定时任务
     * 真TM绕
     * @param context
     * @throws JobExecutionException
     */
    @Override
    protected void executeInternal(JobExecutionContext context) throws JobExecutionException {
        //cronTrigger.getJobDataMap().put(QuartzJob.JOB_KEY, quartzJob);  通过Trigger封装的定时任务类数据
        QuartzJob quartzJob = (QuartzJob) context.getMergedJobDataMap().get(QuartzJob.JOB_KEY);

        // 获取spring bean
        QuartzLogDao quartzLogDao = SpringContextHolder.getBean(QuartzLogDao.class);
        QuartzJobService quartzJobService = SpringContextHolder.getBean(QuartzJobService.class);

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
            QuartzRunnable task = new QuartzRunnable(quartzJob.getBeanName(), quartzJob.getMethodName(),
                    quartzJob.getParams());

//            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(asyncTaskProperties.getCorePoolSize(),
//                    asyncTaskProperties.getMaxPoolSize(),
//                    asyncTaskProperties.getKeepAliveSeconds(),
//                    TimeUnit.SECONDS,
//                    new ArrayBlockingQueue<>(asyncTaskProperties.getQueueCapacity()));

//            Future<?> future = EXECUTOR.submit(task);
//            future.get();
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
            log.setExceptionDetail(e.getMessage());
            quartzJob.setIsPause(false);
            //更新状态
            quartzJobService.updateIsPause(quartzJob);
        } finally {
            quartzLogDao.insert(log);
        }
    }
}
