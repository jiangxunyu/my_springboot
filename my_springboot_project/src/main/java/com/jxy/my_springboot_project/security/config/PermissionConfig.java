package com.jxy.my_springboot_project.security.config;

import com.jxy.my_springboot_project.security.utils.SecurityUtil;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author jxy
 * @Date 2021-08-26
 * 基于自定义注解的方式进行权限验证
 */
@Service(value = "my")
public class PermissionConfig {

    public Boolean check(String ...permissions){
        // 获取当前用户的所有权限
        List<String> perms = SecurityUtil.getUserDetails().getAuthorities().stream().map(GrantedAuthority::getAuthority).collect(Collectors.toList());
        // 判断当前用户的所有权限是否包含接口上定义的权限
        return perms.contains("admin") || Arrays.stream(permissions).anyMatch(perms::contains);
    }
}
