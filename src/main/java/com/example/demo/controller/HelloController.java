package com.example.demo.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController
{
    @GetMapping("/user")
    public String user()
    {
        return "Hello user or admin";
    }

   @GetMapping("/admin")
   public String admin()
   {
       return "Hello admin!";
   }
}
