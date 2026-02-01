package com.saas.subscriptionplatform.model;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="tenant")
@Getter
@Setter
public class Tenant extends BaseEntity {
    @Column(nullable = false,unique = true)
    private String name;
    @Column(name="api_key",nullable = false,unique = true)
    private String apiKey;
    @Column(nullable = false)
    private String status;
}
