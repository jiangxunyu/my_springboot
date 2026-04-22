package com.jxy.my_springboot_project.service;

import com.jxy.my_springboot_project.Bean.Log;
import org.aspectj.lang.ProceedingJoinPoint;
import org.springframework.scheduling.annotation.Async;

/**
 * @author jxy
 * @date 2021/8/30
 * @Description
 */
public interface LogService {

    @Async
    void save(String username, String browser, String ip, ProceedingJoinPoint joinPoint, Log log);
}
