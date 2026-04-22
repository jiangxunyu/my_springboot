package com.jxy.my_springboot_project;

public enum Singleton {
    INSTANCE;

    public void doSomething(){
        System.out.println("doSomething");
    }
}
