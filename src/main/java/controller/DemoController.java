package com.internship.policyportal.controller;

import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin("*")
public class DemoController {

    private List<String> users = new ArrayList<>();

    @GetMapping("/")
    public String home() {
        return "Policy Portal API is running!";
    }

    @PostMapping("/add")
    public String addUser(@RequestBody String name) {
        users.add(name);
        return "User added: " + name;
    }

    @GetMapping("/users")
    public List<String> getUsers() {
        return users;
    }
}