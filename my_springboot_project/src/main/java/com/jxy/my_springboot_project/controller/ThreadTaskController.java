package com.jxy.my_springboot_project.controller;

import com.jxy.my_springboot_project.model.task.TreadTasks;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * @author jxy
 * @date 2021/8/26
 * @Description
 */
@Controller
@RequestMapping("/thread")
public class ThreadTaskController {

    @Autowired
    private TreadTasks treadTasks;

    @GetMapping("/startMysync")
    public void useMySyncTask() {
        treadTasks.startMyTreadTask();
        treadTasks.startMyTreadTask1();
        treadTasks.startMyTreadTask2();
        treadTasks.startMyTreadTask3();
        treadTasks.startMyTreadTask4();
    }

}
