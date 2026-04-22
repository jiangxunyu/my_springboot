package com.jxy.my_springboot_project.controller;

import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

/**
 * @author jxy
 * @date 2021/8/27
 * @Description
 */
@Api("登录接口")
@Controller
@RequestMapping("/login")
public class LoginController {

    @ApiOperation("登录页面")
    @RequestMapping
    public String login(){
        return "/login_page.html";
    }

    @ApiOperation("用户登录")
    @PostMapping("/userLogin")
    @ResponseBody
    public ResponseEntity<Object> login(@RequestParam String username,
                                @RequestParam String password,
                                @RequestParam String code){

        return new ResponseEntity<>(HttpStatus.OK);
    }
}
