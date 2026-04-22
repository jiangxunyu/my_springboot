package com.jxy.my_springboot_project.model.pojo;

import lombok.Data;

import java.io.Serializable;

@Data
public class SysUser implements Serializable {
    private Long id;

    private String account;

    private String description;

    private String password;

    private String name;

}