package com.internship.policyportal.controller;

import com.internship.policyportal.entity.Acknowledgement;
import com.internship.policyportal.repository.AcknowledgementRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/acknowledgements")
public class AcknowledgementController {

    private final AcknowledgementRepository repository;

    public AcknowledgementController(AcknowledgementRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Acknowledgement accept(@RequestBody Acknowledgement ack) {
        ack.setAcceptedAt(LocalDateTime.now());
        return repository.save(ack);
    }

    @GetMapping
    public List<Acknowledgement> getAll() {
        return repository.findAll();
    }
}