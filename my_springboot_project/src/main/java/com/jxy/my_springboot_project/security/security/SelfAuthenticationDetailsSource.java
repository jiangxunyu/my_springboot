package com.jxy.my_springboot_project.security.security;

import org.springframework.security.authentication.AuthenticationDetailsSource;
import org.springframework.security.web.authentication.WebAuthenticationDetails;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;

/**
 * @author jxy
 * @date 2021/8/27
 * @Description 认证所需资源，指定自定义参数类
 */
@Component
public class SelfAuthenticationDetailsSource implements AuthenticationDetailsSource<HttpServletRequest, WebAuthenticationDetails> {

    @Override
    public WebAuthenticationDetails buildDetails(HttpServletRequest httpServletRequest) {
        return new SelfWebAuthenticationDetails(httpServletRequest);
    }
}