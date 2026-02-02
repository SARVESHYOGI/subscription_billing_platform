package com.saas.subscriptionplatform.service;

import com.saas.subscriptionplatform.dto.PlanRequest;
import com.saas.subscriptionplatform.model.Plan;
import com.saas.subscriptionplatform.repository.PlanRepository;
import com.saas.subscriptionplatform.util.TenantContext;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PlanService {

    private final PlanRepository planRepository;

    public Plan createPlan(PlanRequest request) {
        UUID tenantId = TenantContext.getTenantId();

        Plan plan = new Plan();
        plan.setTenantId(tenantId);
        plan.setName(request.getName());
        plan.setPrice(request.getPrice());
        plan.setDurationDays(request.getDurationDays());
        plan.setActive(true);

        return planRepository.save(plan);
    }

    public List<Plan> getPlans() {
        UUID tenantId = TenantContext.getTenantId();
        return planRepository.findByTenantId(tenantId);
    }

    public Plan disablePlan(UUID planId) {
        UUID tenantId = TenantContext.getTenantId();

        Plan plan = planRepository.findById(planId)
                .orElseThrow(() -> new RuntimeException("Plan not found"));

        if (!plan.getTenantId().equals(tenantId)) {
            throw new RuntimeException("Unauthorized access to plan");
        }

        plan.setActive(false);
        return planRepository.save(plan);
    }
}
