package com.jxy.my_springboot_project.service.impl;


import com.jxy.my_springboot_project.mapper.UserDao;
import com.jxy.my_springboot_project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.TransactionSynchronizationManager;

/**
 * @author jxy
 * @date 2021/8/23
 * @Description
 */
@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserDao userDao;

    @Override
    public String findManagerForEmployee(Integer employeeId) {
        String name = userDao.findManagerForEmployee(employeeId);
        return name;
    }

    @Override
    public String findManagerForUser(Integer userId) {
        String name = userDao.findManagerForEmployee(userId);
        return name;
    }

    @Transactional
    public void addPoint() {
        System.out.println(TransactionSynchronizationManager.getCurrentTransactionName());
        System.out.println("addPoint 添加积分 ......");
    }
}
