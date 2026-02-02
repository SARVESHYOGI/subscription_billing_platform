package com.saas.subscriptionplatform.service;

import com.saas.subscriptionplatform.dto.SubscribeRequest;
import com.saas.subscriptionplatform.model.Plan;
import com.saas.subscriptionplatform.model.Subscription;
import com.saas.subscriptionplatform.repository.PlanRepository;
import com.saas.subscriptionplatform.repository.SubscriptionRepository;
import com.saas.subscriptionplatform.util.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;
    private final PlanRepository planRepository;

    public Subscription subscribe(SubscribeRequest request) {
        UUID tenantId = TenantContext.getTenantId();

        // Ensure plan belongs to tenant
        Plan plan = planRepository.findById(request.getPlanId())
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        if (!plan.getTenantId().equals(tenantId) || !Boolean.TRUE.equals(plan.getActive())) {
            throw new RuntimeException("Invalid or inactive plan");
        }

        // Check existing active subscription
        subscriptionRepository
                .findByTenantIdAndUserIdAndStatus(tenantId, request.getUserId(), "ACTIVE")
                .ifPresent(s -> {
                    throw new RuntimeException("User already has an active subscription");
                });

        Subscription subscription = new Subscription();
        subscription.setTenantId(tenantId);
        subscription.setUserId(request.getUserId());
        subscription.setPlanId(request.getPlanId());
        subscription.setStatus("PENDING");

        return subscriptionRepository.save(subscription);
    }

    public List<Subscription> getUserSubscriptions(UUID userId) {
        UUID tenantId = TenantContext.getTenantId();
        return subscriptionRepository.findByTenantIdAndUserId(tenantId, userId);
    }

    // Called by PaymentService later
    public Subscription activateSubscription(UUID subscriptionId, int durationDays) {
        Subscription subscription = subscriptionRepository.findById(subscriptionId)
                .orElseThrow(() -> new RuntimeException("Subscription not found"));

        subscription.setStatus("ACTIVE");
        subscription.setStartDate(Instant.now());
        subscription.setEndDate(Instant.now().plusSeconds(durationDays * 24L * 60L * 60L));

        return subscriptionRepository.save(subscription);
    }
}
