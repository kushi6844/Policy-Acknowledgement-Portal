package com.internship.policyportal.repository;

import com.internship.policyportal.entity.Acknowledgement;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AcknowledgementRepository extends JpaRepository<Acknowledgement, Long> {
    List<Acknowledgement> findByUserId(Long userId);
}