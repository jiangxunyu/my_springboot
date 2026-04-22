package com.example.quartz_test.domain;

import lombok.Data;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * @author erongdu
 * @date 2020-04-13
 */
@Data
public class QuartzJob implements Serializable {

	private static final long serialVersionUID = 1L;

	public static final String JOB_KEY = "JOB_KEY";

    private Long id;

    /** 定时器名称 */
    private String jobName;

    /** Bean名称 */
    private String beanName;

    /** 方法名称 */
    private String methodName;

    /** 参数 */
    private String params;

    /** cron表达式 */
    private String cronExpression;

    /** 状态 */
    private Boolean isPause = false;

    /** 备注 */
    private String remark;

    private Timestamp createTime;

    public @interface Update {}

    public QuartzJob(Long id,String beanName,String cronExpression,String methodName){
        this.id = id;
        this.beanName = beanName;
        this.cronExpression = cronExpression;
        this.methodName = methodName;
    }
}