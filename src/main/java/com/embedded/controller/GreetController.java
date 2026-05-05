package com.embedded.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
@RequestMapping("/greet")// http://localhost:8-081/greet/hello-
// if two method have same url if same annotations either get or post then there is creation of ambiguity problem so to solve this amibuigity use requestmapping
public class GreetController {
    @GetMapping("/hello")

    public String sayHello(Model model){
        model.addAttribute("msg","Good Night");

        return "index";
    }

}
