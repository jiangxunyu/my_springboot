package com.jxy.my_springboot_project.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.activiti.engine.RepositoryService;
import org.activiti.engine.RuntimeService;
import org.activiti.engine.TaskService;
import org.activiti.engine.repository.Deployment;
import org.activiti.engine.repository.ProcessDefinition;
import org.activiti.engine.runtime.ProcessInstance;
import org.activiti.engine.task.Task;
import org.apache.commons.io.IOUtils;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * @author jxy
 * @date 2021/8/19
 * @Description
 */
@Api(tags = "工作流接口")
@RestController
@RequestMapping("/process")
public class ProcessController {
    @Autowired
    private RepositoryService repositoryService;

    @Autowired
    private RuntimeService runtimeService;

    @Autowired
    private TaskService taskService;

    /**
     * 部署流程
     * 将bpmn和png文件部署到数据库中
     */
    @ApiOperation(value = "流程部署",notes = "用来部署流程")
    @GetMapping("/deployment")
    public Map<String,Object> deployment(){
        Deployment deployment = repositoryService.createDeployment()
                .name("部署请假申请流程")
                .addClasspathResource("process/MyFlowListener.bpmn")
                .addClasspathResource("process/MyFlowListener.png")
                .deploy();
        HashMap<String, Object> map = new HashMap<>();
        map.put("msg","请假流程部署成功");
        map.put("流程部署ID",deployment.getId());
        map.put("流程部署名称",deployment.getName());
        map.put("部署时间",deployment.getDeploymentTime());
        return map;
    }

    /**
     * 查询流程定义信息
     * @return
     */
    @GetMapping("getSingle")
    public Map<String, Object> getSingle() {
        //根据流程id获取act_re_procdef表信息
        String deployId = "5001";
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery().deploymentId(deployId).singleResult();
        HashMap<String, Object> map = new HashMap<>();
        map.put("id",processDefinition.getId());
        map.put("name", processDefinition.getName());
        map.put("key", processDefinition.getKey());
        map.put("des", processDefinition.getDescription());
        map.put("version", processDefinition.getVersion());
        map.put("deploymentId", processDefinition.getDeploymentId());
        map.put("resourceName", processDefinition.getResourceName());
        return map;
    }

    /**
     * 启动流程实例
     */
    @PutMapping("/startProcess")
    public Map<String,Object> startProcess(@RequestParam String deploymentId){
        //流程实例id
//        String deploy = "5001";
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery().deploymentId(deploymentId).singleResult();
        String processDefinitionId = processDefinition.getId();  //流程实例
        Map<String, Object> variables = new HashMap<>();
        variables.put("employeeId", 1);
        variables.put("userId", 2);
        //启动流程实例
//        ProcessInstance processInstance = runtimeService.startProcessInstanceById(processDefinitionId);
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(processDefinition.getKey(), variables);
        HashMap<String, Object> map = new HashMap<>();
        String instanceId = processInstance.getId();
        map.put("当前流程实例id:",instanceId);
        return map;
    }

    /**
     * 启动流程实例
     * 指定任务委派人
     */
    @PostMapping("/startProcessWithAssagin")
    public Map<String,Object> startProcessWithAssagin(String deploymentId){
        //根据流程id查询流程定义表act_re_procdef表信息
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery().deploymentId(deploymentId).singleResult();
        HashMap<String, Object> variables = new HashMap<>();
        variables.put("employeeId","张三");
        variables.put("userId","李经理");
        //流程定义key返回流程实例  开启流程
        ProcessInstance processInstance = runtimeService.startProcessInstanceByKey(processDefinition.getKey(), variables);
        HashMap<String, Object> map = new HashMap<>();
        map.put("流程实例ID: ", processInstance.getId());
        map.put("流程定义ID: ",processInstance.getProcessDefinitionId());
        return map;
    }

    /**
     * 查询我的待办任务
     * @param id
     * @return
     */
    @GetMapping("myTask")
    public Map<String, Object> myTask(String id) {
        //根据任务id查询
        Task task = taskService.createTaskQuery().taskId(id).singleResult();
        Map<String, Object> map = new HashMap<>();
        map.put("流程实例ID:", task.getProcessInstanceId());
        map.put("任务ID:", task.getId());
        map.put("任务负责人:", task.getAssignee());
        map.put("任务名称:", task.getName());
        return map;
    }

    /**
     * 查询我的待办任务
     * 通过待办人姓名查找
     * @param name
     * @return
     */
    @GetMapping("myTaskWithName")
    public Map<String, Object> myTaskWithName(String name) {
        //根据任务id查询
        Task task = taskService.createTaskQuery().taskAssignee(name).singleResult();
        //任务列表的展示
        Map<String, Object> map = new HashMap<>();
        map.put("流程实例ID:", task.getProcessInstanceId());
        map.put("任务ID:", task.getId());
        map.put("任务负责人:", task.getAssignee());
        map.put("任务名称:", task.getName());
        return map;
    }

    /**
     * 查询我的待办任务,多个任务查询
     * @param name
     * @return
     */
    @GetMapping("myTaskByName")
    public Map<String, Map<String, Object>> myTaskByName(String name) {
        //我的待办任务
        List<Task> taskList = taskService.createTaskQuery()
                //流程key
                .processDefinitionKey("myProcess_1")
                //指定负责人的任务
                .taskAssignee(name)
                .list();

        //任务列表的展示
        Map<String, Map<String, Object>> maps = new HashMap<>();
        for(Task task : taskList){
            Map<String, Object> map = new HashMap<>();
            map.put("流程实例ID:", task.getProcessInstanceId());
            map.put("任务ID:", task.getId());
            map.put("任务负责人:", task.getAssignee());
            map.put("任务名称:", task.getName());
            maps.put("data", map);
        }
        return maps;
    }

    /**
     * 流程任务处理
     * @param name
     * @return
     */
    @PostMapping("startTask")
    public Map<String, Object> startTask(String processKey,String name) {
        //我的待办任务
        Task task = taskService.createTaskQuery()
                .processDefinitionKey(processKey)
                .taskAssignee(name)
                .singleResult();

//        Task task = taskService.createTaskQuery()
//                .taskAssignee(name)
//                .singleResult();
        //我的任务列表
        Map<String, Object> map = new HashMap<>();
        map.put("流程实例ID:", task.getProcessInstanceId());
        map.put("任务ID:", task.getId());
        map.put("任务负责人:", task.getAssignee());
        map.put("任务名称:", task.getName());
        map.put("msg", name + "->>>提交了任务!");
        //执行审批流程
        taskService.complete(task.getId());
        map.put("result1", name + "->>>的审批结束!");
        //查询下一个任务点
        map.put("result2", name + "->>>前往下一个任务节点!");
        List<Task> taskList = taskService.createTaskQuery().list();
        if(!taskList.isEmpty()) {
            for(Task task1 : taskList){
                map.put("流程实例ID:", task1.getProcessInstanceId());
                map.put("任务ID:", task1.getId());
                map.put("任务负责人:", task1.getAssignee());
                map.put("任务名称:", task1.getName());
            }
        }else {
            map.put("msg", "整个流程审批任务结束!!!");
        }
        return map;
    }

    @PostMapping("startTask1")
    public Map<String, Object> startTask1(String name, String day) {
        //我的待办任务
        Task task = taskService.createTaskQuery()
                .taskAssignee(name)
                .singleResult();
        //我的任务列表的展示
        Map<String, Object> map = new HashMap<>();
        map.put("流程实例ID:", task.getProcessInstanceId());
        map.put("任务ID:", task.getId());
        map.put("任务负责人:", task.getAssignee());
        map.put("任务名称:", task.getName());
        map.put("msg", name + "->>>提交了任务!");

        //网关：设置流程变量day（请假天数）
        Map<String, Object> variables = new HashMap<String, Object>();
        if(StringUtils.isNoneBlank(day)) {
            variables.put("day", day);
        }else {
            variables.put("day", null);
        }
        //在这里我们可以对任务添加评论
        taskService.addComment(task.getId(), task.getProcessInstanceId(), "添加任务评论...");
        //执行审批流程
        taskService.complete(task.getId(),variables);

        map.put("result1", name + "->>>的审批结束!");
        //查询下一个任务点
        map.put("result2", name + "->>>前往下一个任务节点!");
        List<Task> taskList = taskService.createTaskQuery().list();
        if(!taskList.isEmpty()) {
            for(Task task1 : taskList){
                map.put("流程实例ID:", task1.getProcessInstanceId());
                map.put("任务ID:", task1.getId());
                map.put("任务负责人:", task1.getAssignee());
                map.put("任务名称:", task1.getName());
            }
        }else {
            map.put("msg", "整个流程审批任务结束!!!");
        }
        return map;
    }

    /**
     * 设置流程状态
     */
    @PostMapping("/setState")
    public Map<String,Object> suspendSingleProcessInstance(String processDefinitionId,String processDefinitionKey){
        HashMap<String, Object> map = new HashMap<>();
        //查询流程定义对象
        ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processDefinitionId(processDefinitionId).singleResult();
//        ProcessInstance processInstance = runtimeService.createProcessInstanceQuery().processDefinitionKey(processDefinitionKey).singleResult();
        System.out.println("流程id:" + processInstance.getProcessDefinitionId());
        System.out.println("流程状态:" + processInstance.isSuspended());

        if (processInstance.isSuspended()){  //true为暂停状态
            runtimeService.activateProcessInstanceById(processInstance.getId());
            //为true则为暂停状态，可以执行激活操作 ,参数1 ：流程定义id ，参数2：是否激活，参数3：激活时间
//            repositoryService.activateProcessDefinitionById(processInstance.getId(),
//                    true,
//                    null
//            );
            map.put("流程定义："+processInstance.getId(),"已激活");
        }else {
            // 为false则为激活状态，可以设置暂停
            runtimeService.suspendProcessInstanceById(processInstance.getId());
            //为false则为激活状态，可以暂停，参数1 ：流程定义id ，参数2：是否暂停，参数3：暂停时间
//            repositoryService.suspendProcessDefinitionById(processInstance.getId(),
//                    true,
//                    null);
            map.put("流程定义："+processInstance.getId(),"已挂起");
        }
        return map;
    }

    /**
     * 查询出当前所有的流程定义
     */
    @GetMapping("getAll")
    public Map<String, Map<String, Object>> queryProcessDefinition(){
        //list 返回集合
        List<ProcessDefinition> definitionList = repositoryService.createProcessDefinitionQuery()
                .processDefinitionKey("myProcess_1")
                .orderByProcessDefinitionVersion()
                .desc()
                .list();
        //输出流程定义信息
        Map<String, Map<String, Object>> maps = new HashMap<>();
        for (ProcessDefinition processDefinition : definitionList) {
            Map<String, Object> map = new HashMap<>();
            map.put("流程定义 id=",processDefinition.getId());
            map.put("流程定义 name=",processDefinition.getName());
            map.put("流程定义 key=",processDefinition.getKey());
            map.put("流程定义 Version=",processDefinition.getVersion());
            map.put("流程部署ID =",processDefinition.getDeploymentId());
            maps.put("data", map);
        }
        return maps;
    }

    /**
     * 删除流程
     * @return
     */
    @PostMapping("deleteDeployment")
    public Map<String, Object> deleteDeployment() {
        Map<String, Object> map = new HashMap<>();
        // 流程部署id
        String deploymentId = "5001";
        //删除流程定义，如果该流程定义已有流程实例启动则删除时出错
        repositoryService.deleteDeployment(deploymentId, false);
        //设置true 级联删除流程定义，即使该流程有流程实例启动也可以删除，设置为false非级别删除方式
        //repositoryService.deleteDeployment(deploymentId, true);
        map.put("message", "流程ID为："+deploymentId+" 删除成功");
        return map;
    }

    /**
     * 下载流程文件保存至本地,流程bpmn和png
     * @throws IOException
     */
    @PostMapping("download")
    public void  queryBpmnFile() throws IOException {
        ProcessDefinition processDefinition = repositoryService.createProcessDefinitionQuery()
                .processDefinitionKey("myProcess_1")
                .singleResult();
        //获取流程部署id
        String deploymentId = processDefinition.getDeploymentId();
        //获取图片和bpmn信息
        InputStream pngInput = repositoryService.getResourceAsStream(deploymentId, processDefinition.getDiagramResourceName());
        InputStream bpmnInput = repositoryService.getResourceAsStream(deploymentId, processDefinition.getResourceName());

        File file_png = new File("E:/其他文件/myFlow.png");
        File file_bpmn = new File("E:/其他文件/myFlow.bpmn");
        FileOutputStream bpmnOut = new FileOutputStream(file_bpmn);
        FileOutputStream pngOut = new FileOutputStream(file_png);
        IOUtils.copy(pngInput,pngOut);
        IOUtils.copy(bpmnInput,bpmnOut);
        //8、关闭流
        pngOut.close();
        bpmnOut.close();
        pngInput.close();
        bpmnInput.close();
    }

}


















