package com.example.file_upload_down.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

/**
 * @author jxy
 * @date 2021/6/17
 * @Description
 */
@Controller
//@RestController
@RequestMapping("/index")
public class IndexController {

    @RequestMapping("/show")
    public String index(){
        return "../static/index.html";
    }

    @RequestMapping("/show1")
    public ModelAndView index1(){
        return new ModelAndView("index");
    }

    @RequestMapping("/show2")
    public String index2() {
        return "redirect:index1.html";
    }

    @RequestMapping("/show3")
    public String index3() {
        return "/page/index1.html";
    }

    @RequestMapping("/show4")
    public String index4(){
        return "../index2.html";
    }
}
