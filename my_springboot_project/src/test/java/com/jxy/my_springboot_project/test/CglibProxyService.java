package com.jxy.my_springboot_project.test;

import lombok.Data;

@Data
public class CglibProxyService {
    public CglibProxyService(){
    }

    int add(int a,int b){
        return a+b;
    };
}
