package com.jxy.my_springboot_project.quartz.config;

import com.jxy.my_springboot_project.quartz.dao.QuartzJobDao;
import com.jxy.my_springboot_project.quartz.domain.QuartzJob;
import com.jxy.my_springboot_project.quartz.util.QuartzManage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author jxy
 * @date 2021/8/31
 * @Description 定时任务启动类，随着项目启动
 */
@Component
@Slf4j
public class JobRunner implements ApplicationRunner {

    @Autowired
    QuartzJobDao quartzJobDao;
    @Autowired
    QuartzManage quartzManage;

    /**
     * 项目启动时重新激活启用的定时任务
     * @param applicationArguments /
     */
    @Override
    public void run(ApplicationArguments applicationArguments){
        log.debug("--------------------注入定时任务---------------------");
        Map<String, Object> params = new HashMap<String, Object>();
        params.put("isPause", "0");
        List<QuartzJob> quartzJobs = quartzJobDao.listSelective(params);
        quartzJobs.forEach(quartzManage::addJob);
        log.debug("--------------------定时任务注入完成---------------------");
    }
}
