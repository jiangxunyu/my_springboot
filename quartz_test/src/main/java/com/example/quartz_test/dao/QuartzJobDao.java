package com.example.quartz_test.dao;

import com.example.quartz_test.domain.QuartzJob;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.List;

/**
 * @author jxy
 * @date 2021/6/23
 * @Description
 */
@Component
public interface QuartzJobDao {
    List<QuartzJob> listSelective(HashMap<String, Object> params);
}
