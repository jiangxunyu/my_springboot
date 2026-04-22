package com.jxy.my_springboot_project.config;

import com.jxy.my_springboot_project.Bean.UserBean;
import org.springframework.beans.BeansException;
import org.springframework.beans.factory.BeanFactory;
import org.springframework.beans.factory.BeanFactoryAware;
import org.springframework.stereotype.Component;

@Component
public class UserBeanFactory implements BeanFactoryAware {
    private BeanFactory beanFactory;

    @Override
    public void setBeanFactory(BeanFactory beanFactory) throws BeansException {
        this.beanFactory = beanFactory;
    }

    public UserBean getUserBean(){
        UserBean userBean = (UserBean) beanFactory.getBean("userBean");
        return userBean;
    }
}
