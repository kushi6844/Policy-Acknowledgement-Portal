package com.internship.policyportal.service;

import com.internship.policyportal.entity.User;
import com.internship.policyportal.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public User createUser(User user) {
        return repository.save(user);
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

    public User updateUser(Long id, User updatedUser) {
        return repository.findById(id).map(user -> {
            user.setName(updatedUser.getName());
            user.setEmail(updatedUser.getEmail());
            user.setPassword(updatedUser.getPassword());
            user.setRole(updatedUser.getRole());
            return repository.save(user);
        }).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public String deleteUser(Long id) {
        repository.deleteById(id);
        return "User deleted";
    }

    public String loginUser(User loginUser) {
        User user = repository.findByEmail(loginUser.getEmail());

        if (user == null) return "Invalid email";
        if (!user.getPassword().equals(loginUser.getPassword())) return "Invalid password";

        return "Login successful";
    }
}