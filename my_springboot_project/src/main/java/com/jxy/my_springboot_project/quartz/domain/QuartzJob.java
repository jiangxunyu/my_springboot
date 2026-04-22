package com.jxy.my_springboot_project.quartz.domain;

import lombok.Data;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;

import java.io.Serializable;
import java.sql.Timestamp;

/**
 * @author jxy
 * @date 2021/8/30
 * @Description
 */
@Data
public class QuartzJob implements Serializable {

    public static final String JOB_KEY = "JOB_KEY";

    @NotNull(groups = {Update.class})
    private Long id;

    /** 定时器名称 */
    private String jobName;

    /** Bean名称 */
    @NotBlank
    private String beanName;

    /** 方法名称 */
    @NotBlank
    private String methodName;

    /** 参数 */
    private String params;

    /** cron表达式 */
    @NotBlank
    private String cronExpression;

    /** 状态 */
    private Boolean isPause = false;

    /** 备注 */
    @NotBlank
    private String remark;

    private Timestamp createTime;

    public @interface Update {}
}
