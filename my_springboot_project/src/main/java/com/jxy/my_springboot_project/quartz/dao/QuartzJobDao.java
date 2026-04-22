package com.jxy.my_springboot_project.quartz.dao;

import com.jxy.my_springboot_project.model.dao.BaseDao;
import com.jxy.my_springboot_project.quartz.domain.QuartzJob;
import org.apache.ibatis.annotations.Mapper;

/**
 * Dao Interface:QuartzJobDao
 * @author lh@erongdu.com
 * @version 4.0.0
 * @date 2020-4-13
 */
@Mapper
public interface QuartzJobDao extends BaseDao<QuartzJob> {

}