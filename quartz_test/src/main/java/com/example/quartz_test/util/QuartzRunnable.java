package com.example.quartz_test.util;

import org.apache.commons.lang3.StringUtils;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Method;
import java.util.concurrent.Callable;

/**
 * @author jxy
 * @date 2021/6/23
 * @Description
 */
public class QuartzRunnable implements Callable {

    private Object target;
    private Method method;
    private String params;

    public QuartzRunnable(String beanName,String methodName,String params) throws NoSuchMethodException {
        this.target = SpringContextHolder.getBean(beanName);
        this.params = params;

        //带参与不带参数的方法
        if (StringUtils.isNotBlank(params)) {
            this.method = target.getClass().getDeclaredMethod(methodName, String.class);
        } else {
            this.method = target.getClass().getDeclaredMethod(methodName);
        }
    }

    @Override
    public Object call() throws Exception {
        ReflectionUtils.makeAccessible(method);
        //执行类中的方法
        if (StringUtils.isNotBlank(params)){
            method.invoke(target,params);
        }else{
            method.invoke(target);
        }
        return null;
    }
}
