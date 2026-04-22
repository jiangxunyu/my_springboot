package com.jxy.my_springboot_project.service;

/**
 * @author jxy
 * @date 2021/8/23
 * @Description
 */
public interface UserService{
    public String findManagerForEmployee(Integer employeeId);

    public String findManagerForUser(Integer userId);

    void addPoint();

}
