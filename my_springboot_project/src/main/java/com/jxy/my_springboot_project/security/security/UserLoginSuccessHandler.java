package com.jxy.my_springboot_project.security.security;

import com.jxy.my_springboot_project.security.config.SecurityProperties;
import com.jxy.my_springboot_project.security.utils.JWTTokenUtil;
import com.jxy.my_springboot_project.security.utils.ResultUtil;
import com.jxy.my_springboot_project.security.utils.SpringContextHolder;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.util.HashMap;
import java.util.Map;

/**
 * @author jxy
 * @date 2021/8/26
 * @Description  登录成功处理类
 */
@Slf4j
@Component
public class UserLoginSuccessHandler implements AuthenticationSuccessHandler {

    private static SecurityProperties securityProperties = SpringContextHolder.getBean(SecurityProperties.class);

    /**
     * 登录成功返回结果
     * @Author Sans
     * @CreateTime 2019/10/3 9:27
     */
    @Override
    public void onAuthenticationSuccess(HttpServletRequest request, HttpServletResponse response, Authentication authentication){
        // 组装JWT
        String token = JWTTokenUtil.createAccessToken(authentication);
        token = securityProperties.tokenPrefix + token;
        // 封装返回参数
        Map<String,Object> resultData = new HashMap<>();
        resultData.put("code","200");
        resultData.put("msg", "登录成功");
        resultData.put("token",token);
        ResultUtil.responseJson(response,resultData);
    }
}

