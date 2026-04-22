package com.jxy.my_springboot_project.security.security;

import org.springframework.security.web.authentication.WebAuthenticationDetails;

import javax.servlet.http.HttpServletRequest;

/**
 * @author jxy
 * @date 2021/8/27
 * @Description 自定义登录验证所需参数
 */
public class SelfWebAuthenticationDetails extends WebAuthenticationDetails {

    private final String username;
    private final String password;

    private final String code;

    public SelfWebAuthenticationDetails(HttpServletRequest request) {
        super(request);
        this.code = request.getParameter("code");
        this.username = request.getParameter("username");
        this.password = request.getParameter("password");
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public String getCode() {
        return code;
    }
}
