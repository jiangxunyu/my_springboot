package com.jxy.my_springboot_project.controller;

import com.jxy.my_springboot_project.service.impl.AsyncService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/test")
public class AsyncController {

    @Autowired
    private AsyncService asyncService;

    @GetMapping(value = "/do-test")
    public String doTest(){
        asyncService.testAsync();
        return "success";
    }
}
