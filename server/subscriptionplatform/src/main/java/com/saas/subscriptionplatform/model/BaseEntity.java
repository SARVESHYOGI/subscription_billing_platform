package com.saas.subscriptionplatform.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.util.UUID;

@MappedSuperclass
@Getter
@Setter
public abstract class BaseEntity {
    @Id
    @Column(nullable = false,updatable = false)
    private UUID id;

    @Column(name="created_at",nullable = false,updatable = false)
    private Instant createdAt;

    @Column(name="updated_at",nullable = false)
    private Instant updatedAt;

    @PrePersist
    public void onCreate(){
        this.id=UUID.randomUUID();
        this.createdAt=Instant.now();
        this.updatedAt=Instant.now();
    }
    @PreUpdate
    public void onUpdate(){
        this.updatedAt=Instant.now();
    }
}
