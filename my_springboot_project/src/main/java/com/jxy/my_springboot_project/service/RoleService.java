package com.jxy.my_springboot_project.service;

import com.jxy.my_springboot_project.model.pojo.SysUser;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

/**
 * @author jxy
 * @date 2021/8/25
 * @Description
 */
public interface RoleService {
    Collection<? extends GrantedAuthority> mapToGrantedAuthorities(SysUser sysUser);

}
