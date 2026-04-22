package com.jxy.my_springboot_project.Bean;

import org.springframework.stereotype.Component;

/**
 * @author jxy
 * @date 2021/8/23
 * @Description
 */
@Component
public class UserBean {

    public String getEmpId() {
        return "张三";
    }

    public String getUserId() {
        return "李经理";
    }
}
