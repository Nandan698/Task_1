package pl.edu.vistula.task_1.controller;


import  org.springframework.stereotype.Controller;
import  org.springframework.ui.Model;
//import  org.springframework.web.bind.annotation.RestController;
import  org.springframework.web.bind.annotation.GetMapping;
import  org.springframework.web.bind.annotation.RequestParam;

@Controller
//@RestController
public class HelloController {
    @GetMapping(value = "/")
    public String hello() {
        return "Hello Vistula, This is my first Spring Controller!";
    }
    @GetMapping(value = "/greeting")
    public String greeting(@RequestParam(name = "name",required = false,defaultValue = "World") String name,Model model) {
        model.addAttribute("name",name);
        return "greeting";
    }
}