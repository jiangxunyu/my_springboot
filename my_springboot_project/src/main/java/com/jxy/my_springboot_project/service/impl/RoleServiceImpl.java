package com.jxy.my_springboot_project.service.impl;

import com.jxy.my_springboot_project.model.dao.RoleMapper;
import com.jxy.my_springboot_project.model.pojo.Role;
import com.jxy.my_springboot_project.model.pojo.SysUser;
import com.jxy.my_springboot_project.service.RoleService;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;
import org.springframework.util.CollectionUtils;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

/**
 * @author jxy
 * @date 2021/8/25
 * @Description
 */
@Service
public class RoleServiceImpl implements RoleService {

    @Autowired
    private RoleMapper roleMapper;

    @Override
    public Collection<? extends GrantedAuthority> mapToGrantedAuthorities(SysUser sysUser) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("userId",sysUser.getId());
        List<Role> roles = roleMapper.listSelective(map);
        if(CollectionUtils.isEmpty(roles)) {
            return new ArrayList<GrantedAuthority>();
        }
        //获取所有权限
        List<String> permission = roles.stream().filter(role -> StringUtils.isNotBlank(role.getRole())).map(Role::getRole).collect(Collectors.toList());
        //这是把permission当参数传进SimpleGrantedAuthority构造函数循环new出来啊，我看呆了
        Collection<SimpleGrantedAuthority> grantedAuthorities = permission.stream().map(SimpleGrantedAuthority::new).collect(Collectors.toList());
        return grantedAuthorities;
    }

}
