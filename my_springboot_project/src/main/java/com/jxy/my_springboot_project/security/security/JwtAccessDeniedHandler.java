package com.jxy.my_springboot_project.security.security;

import com.jxy.my_springboot_project.security.utils.ResultUtil;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @author jxy
 * @date 2021/8/26
 * @Description  暂无权限处理类
 */
@Component
public class JwtAccessDeniedHandler implements AccessDeniedHandler {
    /**
     * 暂无权限返回结果
     * @Author Sans
     * @CreateTime 2019/10/3 8:41
     */
    @Override
    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException exception) throws IOException {
        ResultUtil.responseJson(response, ResultUtil.resultCode(403,"未授权"));
        //当用户在没有授权的情况下访问受保护的REST资源时，将调用此方法发送403 Forbidden响应
//        response.sendError(HttpServletResponse.SC_FORBIDDEN, exception.getMessage());
    }
}

