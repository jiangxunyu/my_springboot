package com.jxy.my_springboot_project.test;

import com.google.common.collect.ImmutableMap;

import java.util.function.Consumer;
import java.util.function.Function;

public class Test1 {

    private static final ImmutableMap<Integer, Function<Person, String>> PERSON_TYPE_MAP = ImmutableMap.<Integer, Function<Person, String>>builder()
            .put(1, person -> String.format("我要这么展示,name:%s", person.getName()))
            .put(2, person -> String.format("我要这么展示,name:,age:%s",person.getName(),person.getAge())).build();


    static Function<Integer,String> function=new Function() {
        @Override
        public String apply(Object o) {
            //写业务逻辑
            return "o";
        }
    };


    public static String validateValue(Integer num,Function<Integer,String> function){
        return function.apply(num);
    }


    public static void main(String[] args) {
        int num = 2;

        Person person = new Person();
        String desc = PERSON_TYPE_MAP.get(num).apply(person);
        System.out.println(desc);


        String str1=function.apply(num);
        System.out.println(str1);

        String s = validateValue(num, new Function() {
            @Override
            public String apply(Object o) {
                //写业务逻辑
                return "o";
            }
        });

        System.out.println(s);

        Consumer<String> consumer = new Consumer(){

            @Override
            public void accept(Object o) {
                //业务
            }
        };

        consumer.accept("");
    }
}


































































