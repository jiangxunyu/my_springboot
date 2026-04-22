package com.jxy.my_springboot_project.model.dao;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.jxy.my_springboot_project.model.pojo.Config;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ConfigMapper extends BaseMapper<Config> {
    int deleteByPrimaryKey(Integer id);

    int insert(Config record);

    int insertSelective(Config record);

    Config selectByPrimaryKey(Integer id);

    int updateByPrimaryKeySelective(Config record);

    int updateByPrimaryKey(Config record);

    void updateByName(Config config);
}