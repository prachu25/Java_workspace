package com.spring.security.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.security.dto.LoginRequestDTO;
import com.spring.security.dto.UserRequestDTO;
import com.spring.security.service.UserService;

import jakarta.validation.Valid;

@Validated
@RestController
@RequestMapping("/api/auth")
public class UserController {

    private UserService userServ;

    public UserController(UserService userService) {
        this.userServ = userService;
    }

    // 1. Register User
    @PostMapping("/register")
    public String registerUser(@Valid @RequestBody UserRequestDTO request) {
        return userServ.registerUser(request);
    }

    // 2. Login User
    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequestDTO request) {

        String response = userServ.login(request);

        return ResponseEntity.ok(response);
    }

    // msg
    @GetMapping("/msg")
    public String getMessage() {

        return "Hello User";
    }

}
