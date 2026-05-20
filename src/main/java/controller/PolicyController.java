package com.internship.policyportal.controller;

import com.internship.policyportal.entity.Policy;
import com.internship.policyportal.repository.PolicyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/policy")
public class PolicyController {

    @Autowired
    private PolicyRepository policyRepository;

    @GetMapping
    public List<Policy> getPolicies() {
        return policyRepository.findAll();
    }
}