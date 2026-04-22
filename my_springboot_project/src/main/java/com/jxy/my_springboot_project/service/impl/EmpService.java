package com.jxy.my_springboot_project.service.impl;

import com.jxy.my_springboot_project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author jxy
 * @date 2021/8/23
 * @Description
 */
@Component
public class EmpService {
    @Autowired
    private UserService userService;

    public String findManagerForEmployee(Integer employeeId){
        return userService.findManagerForEmployee(employeeId);
    }

    public String findManagerForUser(Integer userId){
        return userService.findManagerForUser(userId);
    }
}
