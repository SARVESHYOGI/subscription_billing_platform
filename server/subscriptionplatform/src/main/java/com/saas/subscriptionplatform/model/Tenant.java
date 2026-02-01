package com.saas.subscriptionplatform.model;


import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="tenant")
@Getter
@Setter
public class Tenant extends BaseEntity {
    private String name;
    private String apiKey;
    private String status;
}
