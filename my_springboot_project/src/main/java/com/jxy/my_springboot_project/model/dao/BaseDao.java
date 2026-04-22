package com.jxy.my_springboot_project.model.dao;

import java.io.Serializable;
import java.util.List;
import java.util.Map;

public interface BaseDao<T extends Serializable> {

    int insert(T t);

    int update(T t);

    List<T> listSelective(Map<String, Object> params);
}