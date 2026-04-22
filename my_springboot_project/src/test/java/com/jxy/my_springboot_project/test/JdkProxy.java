package com.jxy.my_springboot_project.test;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

public class JdkProxy {
    public static void main(String[] args) {
        CalculateService calculateService = new CalculateServiceImpl();
        InvocationHandler invocationHandler = new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                System.out.println("================方法执行前=================");
                Object invoke = method.invoke(calculateService, args);
                System.out.println("===========方法执行后===========");
                return invoke;
            }
        };
        CalculateService calService = (CalculateService) Proxy.newProxyInstance(CalculateService.class.getClassLoader(),
                calculateService.getClass().getInterfaces(), invocationHandler);
        int result = calService.add(1, 2);
        System.out.println(result);
    }
}
