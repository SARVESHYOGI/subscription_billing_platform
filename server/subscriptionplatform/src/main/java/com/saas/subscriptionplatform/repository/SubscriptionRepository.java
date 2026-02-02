package com.saas.subscriptionplatform.repository;

import com.saas.subscriptionplatform.model.Subscription;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface SubscriptionRepository extends JpaRepository<Subscription, UUID> {

    Optional<Subscription> findByTenantIdAndUserIdAndStatus(
            UUID tenantId, UUID userId, String status
    );

    List<Subscription> findByTenantIdAndUserId(UUID tenantId, UUID userId);
}