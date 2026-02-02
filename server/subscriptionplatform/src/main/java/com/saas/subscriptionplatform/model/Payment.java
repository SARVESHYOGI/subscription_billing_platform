package com.saas.subscriptionplatform.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "payment")
@Getter
@Setter
public class Payment extends BaseEntity {

    @Column(nullable = false)
    private UUID tenantId;

    private UUID subscriptionId; // nullable for tenant → platform payments

    @Column(nullable = false)
    private Double amount;

    @Column(nullable = false)
    private String payerType; // USER / TENANT

    @Column(nullable = false)
    private String status; // SUCCESS / FAILED
}