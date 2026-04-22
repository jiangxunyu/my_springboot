package com.jxy.my_springboot_project.quartz.task;

import com.jxy.my_springboot_project.service.MailService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author jxy
 * @date 2021/8/31
 * @Description 要执行的任务类
 */
@Component
@Slf4j
public class TestTask {

    @Autowired
    private MailService mailService;

    public void testTask(){
        mailService.sendSimpleMail("2469193981@qq.com","测试邮件","这是一款测试邮件");
        System.out.println("这是一个定时发送邮件测试任务");
    }
}
