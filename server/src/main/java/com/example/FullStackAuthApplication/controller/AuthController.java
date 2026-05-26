package com.example.FullStackAuthApplication.controller;

import com.example.FullStackAuthApplication.dto.SignupRequest;
import com.example.FullStackAuthApplication.dto.loginRequest;
import com.example.FullStackAuthApplication.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://192.168.1.24:3000")
@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping(path = "/signup")
    public ResponseEntity<String> register(@RequestBody SignupRequest signupRequest){
        String registered = authService.signup(signupRequest);
        return ResponseEntity.ok(registered);
    }

    @PostMapping(path = "/login")
    public ResponseEntity<String> login(@RequestBody loginRequest loginRequest){
        String token = authService.login(loginRequest);
        return ResponseEntity.ok(token);
    }
}
