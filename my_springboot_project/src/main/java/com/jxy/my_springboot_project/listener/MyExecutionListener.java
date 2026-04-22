package com.jxy.my_springboot_project.listener;

import org.activiti.engine.delegate.DelegateExecution;
import org.activiti.engine.delegate.ExecutionListener;
import org.springframework.stereotype.Component;

/**
 * @author jxy
 * @date 2021/8/25
 * @Description
 */
@Component
public class MyExecutionListener implements ExecutionListener {
    @Override
    public void notify(DelegateExecution execution) throws Exception {
        System.out.println("============executionListener start============");
        String eventName = execution.getEventName();
        String currentActivityId = execution.getCurrentActivityId();
        System.out.println("事件名称:" + eventName);
        System.out.println("ActivitiId:" + currentActivityId);
        System.out.println("============executionListener  end============");
    }
}
