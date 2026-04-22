package com.jxy.my_springboot_project.model.dao;

import com.jxy.my_springboot_project.Bean.Log;

/**
 * @author jxy
 * @date 2021/8/30
 * @Description
 */
public interface LogDao extends BaseDao<Log>{

    int deleteByLogType(String logType);

}
