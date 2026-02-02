package com.saas.subscriptionplatform.service;

import com.saas.subscriptionplatform.dto.AccessResponse;
import com.saas.subscriptionplatform.model.Subscription;
import com.saas.subscriptionplatform.repository.SubscriptionRepository;
import com.saas.subscriptionplatform.util.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AccessService {

    private final SubscriptionRepository subscriptionRepository;

    public AccessResponse checkAccess(UUID userId) {
        UUID tenantId = TenantContext.getTenantId();

        Subscription subscription = subscriptionRepository
                .findByTenantIdAndUserIdAndStatus(tenantId, userId, "ACTIVE")
                .orElse(null);

        if (subscription == null) {
            return new AccessResponse(false, "No active subscription");
        }

        if (subscription.getEndDate() != null &&
                subscription.getEndDate().isBefore(Instant.now())) {
            return new AccessResponse(false, "Subscription expired");
        }

        return new AccessResponse(true, "Access granted");
    }
}