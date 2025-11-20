package com.example.demo.controller;


import com.example.demo.config.JwtUtil;
import com.example.demo.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {



    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;



    @PostMapping("/login")
    public String login(@RequestBody User user)
    {

        Authentication auth = authenticationManager.authenticate(new
                UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

        String role = auth.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");

        return jwtUtil.generateToken(user.getUsername(), role);
    }

}
