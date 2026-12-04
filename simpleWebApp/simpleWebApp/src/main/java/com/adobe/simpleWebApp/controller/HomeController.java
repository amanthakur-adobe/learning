package com.adobe.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @RequestMapping("/")
    /*@ResponseBody*/
    public String greet(){
        return "Hello Aman !! You're Welcome !";
    }

    @RequestMapping("/about")
    public String about(){
        return "Nothing here as of now. Move ahead !!";
    }
}
