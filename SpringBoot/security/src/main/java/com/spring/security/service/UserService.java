package com.spring.security.service;

import java.util.List;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.spring.security.dto.LoginRequestDTO;
import com.spring.security.dto.UserRequestDTO;
import com.spring.security.entity.User;
import com.spring.security.exception.DuplicateEmailException;
import com.spring.security.exception.InvalidCredentialsException;
import com.spring.security.repository.UserRepository;

@Service
public class UserService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 1. Register User
    public String registerUser(UserRequestDTO request) {

        if (userRepo.findByEmail(request.getEmail()).isPresent()) {
            throw new DuplicateEmailException("Email already registered!");
        }

        User user = new User();

        user.setUsername(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        userRepo.save(user);

        return "User Registered Successfully!";
    }

    // 2. Login User
    public String login(LoginRequestDTO dto) {

        // find by email
        User user = userRepo.findByEmail(dto.getEmail())
                .orElseThrow(() -> new InvalidCredentialsException("Invalid email or password!"));

        // verify password
        if (!passwordEncoder.matches(
                dto.getPassword(),
                user.getPassword())) {

            throw new InvalidCredentialsException("Invalid email or password");
        }

        return "Login Successful";

    }

}
