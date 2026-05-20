package com.internship.policyportal.controller;

import com.internship.policyportal.entity.User;
import com.internship.policyportal.repository.UserRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    private final UserRepository userRepository;

    public AuthController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return userRepository.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User existingUser = userRepository.findByEmail(user.getEmail());

        if (existingUser == null) return "Invalid email";
        if (!existingUser.getPassword().equals(user.getPassword())) return "Invalid password";

        return "Login successful";
    }
}