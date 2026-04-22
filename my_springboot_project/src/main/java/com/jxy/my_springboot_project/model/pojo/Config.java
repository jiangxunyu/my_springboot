package com.jxy.my_springboot_project.model.pojo;

import lombok.Data;

import java.util.Date;

@Data
public class Config {
    private Integer id;

    private String name;

    private String value;

    private String remark;

    private Date createTime;

    private Date updateTime;
}