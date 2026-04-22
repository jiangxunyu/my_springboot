package com.jxy.my_springboot_project.quartz.service;

import com.jxy.my_springboot_project.quartz.domain.QuartzJob;

/**
 * @author jxy
 * @date 2021/8/31
 * @Description
 */
public interface QuartzJobService {
    void updateIsPause(QuartzJob quartzJob);
}
