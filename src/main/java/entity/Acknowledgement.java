package com.internship.policyportal.entity;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "acknowledgements")
public class Acknowledgement {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId;
    private Long policyId;
    private LocalDateTime acceptedAt;

    public Acknowledgement() {
    }

    public Acknowledgement(Long id, Long userId, Long policyId, LocalDateTime acceptedAt) {
        this.id = id;
        this.userId = userId;
        this.policyId = policyId;
        this.acceptedAt = acceptedAt;
    }

    public Long getId() {
        return id;
    }

    public Long getUserId() {
        return userId;
    }

    public Long getPolicyId() {
        return policyId;
    }

    public LocalDateTime getAcceptedAt() {
        return acceptedAt;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public void setPolicyId(Long policyId) {
        this.policyId = policyId;
    }

    public void setAcceptedAt(LocalDateTime acceptedAt) {
        this.acceptedAt = acceptedAt;
    }
}