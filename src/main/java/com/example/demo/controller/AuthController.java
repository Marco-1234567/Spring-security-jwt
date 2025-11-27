package com.example.demo.controller;


import com.example.demo.config.JwtUtil;
import com.example.demo.dto.JwtDto;
import com.example.demo.model.Role;
import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import io.jsonwebtoken.Claims;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
public class AuthController {



    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    UserRepository repository;


    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody User user)
    {

        Authentication auth = authenticationManager.authenticate(new
                UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword()));

        String role = auth.getAuthorities().iterator().next().getAuthority().replace("ROLE_", "");

        String accessToken =  jwtUtil.generateToken(user.getUsername(), role);
        String refreshToken = jwtUtil.generateRefreshToken(user.getUsername());

        User userToUpdate = repository.findByUsername(user.getUsername()).orElseThrow(() -> new RuntimeException("User does not exist"));
        userToUpdate.setRefreshToken(refreshToken);
        repository.save(userToUpdate);

        return ResponseEntity.ok(new JwtDto(accessToken, refreshToken));
    }


    @PostMapping("/refresh")
    public ResponseEntity<?> refresh(@RequestParam String refreshToken)
    {
        Claims claims;

        try
        {
            claims = jwtUtil.extractClaims(refreshToken);
        }catch (Exception e)
        {
            return ResponseEntity.status(403).body("Invalid refresh token");
        }

        String username = claims.getSubject();

        User user = repository.findByUsername(username).orElseThrow(() -> new RuntimeException("User not found"));

        if (!refreshToken.equals(user.getRefreshToken()))
        {
            return ResponseEntity.status(403).body("Invalid refresh token");
        }

        String role = user.getRoles().stream().map(Role::getName).toList().getFirst();

        String newAccessToken = jwtUtil.generateToken(username, role);

        return ResponseEntity.ok(new JwtDto(newAccessToken, refreshToken));
    }


}
