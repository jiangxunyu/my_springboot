package com.jxy.my_springboot_project.quartz.service.impl;

import com.jxy.my_springboot_project.quartz.dao.QuartzJobDao;
import com.jxy.my_springboot_project.quartz.dao.QuartzLogDao;
import com.jxy.my_springboot_project.quartz.domain.QuartzJob;
import com.jxy.my_springboot_project.quartz.service.QuartzJobService;
import com.jxy.my_springboot_project.quartz.util.QuartzManage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.CacheConfig;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author jxy
 * @date 2021/8/31
 * @Description
 */
@Service
@CacheConfig
@Transactional(propagation = Propagation.SUPPORTS, readOnly = true, rollbackFor = Exception.class)
public class QuartzJobServiceImpl implements QuartzJobService {

    @Autowired
    QuartzJobDao quartzJobDao;
    @Autowired
    QuartzLogDao quartzLogDao;
    @Autowired
    QuartzManage quartzManage;


    @Override
    public void updateIsPause(QuartzJob quartzJob) {
        if (quartzJob.getIsPause()) {  //如果为暂停状态，则恢复任务  这里的true表示1，数据库设计的1对应暂停，什么傻逼设计，不绕麽
            quartzManage.resumeJob(quartzJob);
            quartzJob.setIsPause(false);
        } else {   //如果为运行状态，则暂停任务
            quartzManage.pauseJob(quartzJob);
            quartzJob.setIsPause(true);
        }
        quartzJobDao.update(quartzJob);
    }
}
