package com.example.quartz_test.config;

import com.example.quartz_test.domain.QuartzJob;
import com.example.quartz_test.util.QuartzManage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * @author jxy
 * @date 2021/6/23
 * @Description 实现ApplicationRunner项目启动就触发定时任务
 */
@Component
@Slf4j
public class JobRunner implements ApplicationRunner {

//    @Autowired
//    QuartzJobDao quartzJobDao;
    @Autowired
    QuartzManage quartzManage;

    @Override
    public void run(ApplicationArguments args) throws Exception {
        log.debug("----注入定时任务----");
        HashMap<String, Object> params = new HashMap<>();
        params.put("isPause","0");
//        List<QuartzJob> quartzJobs = quartzJobDao.listSelective(params);
        List<QuartzJob> quartzJobs = new ArrayList<>();
        QuartzJob quartzJob1 = new QuartzJob(1L,"testTask1","0/10 * * * * ?","test1");
        QuartzJob quartzJob2 = new QuartzJob(2L,"testTask1","0/10 * * * * ?","test2");
        QuartzJob quartzJob3 = new QuartzJob(3L,"testTask2","0/10 * * * * ?","test1");
        QuartzJob quartzJob4 = new QuartzJob(4L,"testTask2","0/10 * * * * ?","test2");
        quartzJobs.add(quartzJob1);
        quartzJobs.add(quartzJob2);
        quartzJobs.add(quartzJob3);
        quartzJobs.add(quartzJob4);
        quartzJobs.forEach(quartzManage::addJob);

    }
}
