package com.jxy.my_springboot_project.mapper;

import org.apache.ibatis.annotations.Mapper;

/**
 * @author jxy
 * @date 2021/8/23
 * @Description
 */
@Mapper
public interface UserDao {
    String findManagerForEmployee(Integer id);
}
