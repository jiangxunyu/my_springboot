package com.jxy.my_springboot_project.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.jxy.my_springboot_project.model.pojo.Role;
import com.jxy.my_springboot_project.model.pojo.SysUser;

import java.util.List;

/**
 * @author jxy
 * @date 2021/8/25
 * @Description
 */
public interface SysUserService extends IService<SysUser> {

    SysUser findByName(String username);

    List<Role> selectSysRoleByUserId(Long id);

//    List<SysUser> list();

    public void register();
}
