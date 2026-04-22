package com.jxy.my_springboot_project.security.service;

import com.jxy.my_springboot_project.execption.BadRequestException;
import com.jxy.my_springboot_project.model.pojo.SysUser;
import com.jxy.my_springboot_project.security.vo.JwtUser;
import com.jxy.my_springboot_project.service.RoleService;
import com.jxy.my_springboot_project.service.SysUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * @author jxy
 * @date 2021/8/25
 * @Description
 */
@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    @Autowired
    private SysUserService sysUserService;

    @Autowired
    private RoleService roleService;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        SysUser sysUser = sysUserService.findByName(username);
        if (sysUser == null){
            throw new BadRequestException("账号不存在");
        }else{
            JwtUser jwtUser = (JwtUser) createJwtUser(sysUser);
            return jwtUser;
        }
    }

    private UserDetails createJwtUser(SysUser sysUser) {
        return new JwtUser(
                sysUser.getId(),
                sysUser.getName(),
                sysUser.getPassword(),
                //封装用户权限
                roleService.mapToGrantedAuthorities(sysUser)
        );
    }
}
