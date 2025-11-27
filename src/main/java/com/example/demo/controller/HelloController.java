package com.example.demo.controller;


import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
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
   public ResponseEntity<?> admin()
   {
       return ResponseEntity.ok( "Hello admin!");
   }
}
