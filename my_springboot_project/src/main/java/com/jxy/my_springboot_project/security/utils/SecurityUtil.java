package com.jxy.my_springboot_project.security.utils;

import com.jxy.my_springboot_project.execption.BadRequestException;
import com.jxy.my_springboot_project.security.vo.JwtUser;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.context.SecurityContextHolder;

/**
 * Security工具类
 * @Author Sans
 * @CreateTime 2019/10/2 13:16
 */
public class SecurityUtil {

    /**
     * 私有化构造器
     */
    private SecurityUtil(){}

    public static JwtUser getUserDetails() {
        JwtUser jwtUser;
        try {
            jwtUser = (JwtUser) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        } catch (Exception e) {
            throw new BadRequestException(HttpStatus.UNAUTHORIZED, "登录状态过期");
        }
        return jwtUser;
    }

    /**
     * 获取系统用户名称
     * @return 系统用户名称
     */
    public static String getUsername(){
        JwtUser jwtUser = getUserDetails();
        return jwtUser.getUsername();
    }
    /**
     * 获取系统用户id
     *
     * @return 系统用户id
     */
    public static Long getUserId() {
        JwtUser jwtUser = getUserDetails();
        return jwtUser.getId();
    }
}