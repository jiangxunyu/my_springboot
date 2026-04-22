package com.jxy.my_springboot_project.listener;

import org.activiti.engine.delegate.DelegateTask;
import org.activiti.engine.delegate.TaskListener;
import org.springframework.stereotype.Component;

/**
 * @author jxy
 * @date 2021/8/25
 * @Description
 */
@Component
public class MyTaskListener implements TaskListener {
    @Override
    public void notify(DelegateTask delegateTask) {
        System.out.println("============TaskListener start============");
        String taskDefinitionKey = delegateTask.getTaskDefinitionKey();
        String eventName = delegateTask.getEventName();
        String name = delegateTask.getName();
        System.out.println("当前任务名称:"+name);
        System.out.println("事件名称:" + eventName);
        System.out.println("taskDefinitionKey:" + taskDefinitionKey);
        System.out.println("============TaskListener end============");
        //		if(delegateTask.getName().equals("创建出差申请") && delegateTask.getEventName().equals("create")){
//            //这里指定任务负责人
//            delegateTask.setAssignee("张三");
    }
}
