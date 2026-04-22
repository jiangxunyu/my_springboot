package com.jxy.my_springboot_project.test;

import org.springframework.cglib.proxy.Enhancer;
import org.springframework.cglib.proxy.MethodInterceptor;
import org.springframework.cglib.proxy.MethodProxy;

import java.lang.reflect.Method;

public class CglibProxy {
    public static void main(String[] args) {
        CglibProxyService cglibProxyService = new CglibProxyService();
        MethodInterceptor interceptor = new MethodInterceptor() {
            @Override
            public Object intercept(Object o, Method method, Object[] objects, MethodProxy methodProxy) throws Throwable {
                System.out.println("==============方法执行前=============");
                Object invoke = method.invoke(cglibProxyService, objects);
                System.out.println("==============方法执行后=============");
                return invoke;
            }
        };
        Enhancer enhancer = new Enhancer();
        enhancer.setClassLoader(CglibProxyService.class.getClassLoader());
        enhancer.setSuperclass(CglibProxyService.class);
        enhancer.setCallback(interceptor);

        CglibProxyService cglibService = (CglibProxyService) enhancer.create();
        int add = cglibService.add(3, 4);
        System.out.println(add);
    }
}
