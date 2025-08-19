package com.example.jenkins_demo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class MainController {
    @GetMapping("")
    public  String getString(){
        return "Hello World";
    }

    @PostMapping
    public String takeString(String par1,String par2){
        return  "post mapping"+par1+par2;
    }
}
