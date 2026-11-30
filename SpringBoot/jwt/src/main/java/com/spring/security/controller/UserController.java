package com.spring.security.controller;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.spring.security.dto.LoginRequestDTO;
import com.spring.security.dto.LoginResponseDTO;
import com.spring.security.dto.UserRequestDTO;
import com.spring.security.service.JwtService;
import com.spring.security.service.UserService;

import jakarta.validation.Valid;

@Validated
@RestController
@RequestMapping("/api/auth")
public class UserController {

    private final UserService userServ;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    public UserController(
            UserService userService,
            AuthenticationManager authenticationManager,
            JwtService jwtService) {

        this.userServ = userService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    // Register User
    @PostMapping("/register")
    public String registerUser(@Valid @RequestBody UserRequestDTO request) {
        return userServ.registerUser(request);
    }

    // Login User and Generate JWT
    @PostMapping("/login")
    public LoginResponseDTO login(@RequestBody LoginRequestDTO request) {

        Authentication authenticationRequest = UsernamePasswordAuthenticationToken.unauthenticated(
                request.getEmail(),
                request.getPassword());

        Authentication authentication = authenticationManager.authenticate(authenticationRequest);

        String token = jwtService.generateToken(authentication);

        return new LoginResponseDTO(token);
    }

    // msg
    @GetMapping("/msg")
    public String getMessage() {

        return "Hello User";
    }

}
