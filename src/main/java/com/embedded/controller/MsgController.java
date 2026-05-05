package com.embedded.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@Controller//for develping web application
@RequestMapping("/Welcome")
// http://localhost:8-081/Welcome/hello----> hello is method level url and welcome is class level url
//@RestController// use when you developuing distributed  application. and every method return as direct response not view opage.it is the combination of responsebody and controller
public class MsgController {
    @GetMapping("/hello")
    public String WelcomeMsg(Model model){

        model.addAttribute("msg","Hello,Good morning");

        return "index";
    }
//    @GetMapping("/hello")
//    @ResponseBody// to show msg as response not view use this.
//    public String sayHello(){
//        String msg="hello,how are you";
//        return msg;
//    }



}
