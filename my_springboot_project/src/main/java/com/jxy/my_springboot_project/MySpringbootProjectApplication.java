package com.jxy.my_springboot_project;

import com.jxy.my_springboot_project.security.utils.SpringContextHolder;
import org.activiti.spring.boot.SecurityAutoConfiguration;
import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.context.annotation.Bean;
import org.springframework.scheduling.annotation.EnableAsync;
import org.springframework.transaction.annotation.EnableTransactionManagement;

import javax.annotation.PostConstruct;

@SpringBootApplication(exclude = SecurityAutoConfiguration.class)
@EnableAsync
@EnableCaching
@MapperScan("com.jxy.my_springboot_project.model.dao")
@EnableTransactionManagement
public class MySpringbootProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(MySpringbootProjectApplication.class, args);
    }

    @PostConstruct
    @Bean
    public SpringContextHolder springContextHolder() {
        return new SpringContextHolder();
    }

//    @PostConstruct
//    @Bean
//    public SecurityProperties securityProperties(){
//        return new SecurityProperties();
//    }
}
