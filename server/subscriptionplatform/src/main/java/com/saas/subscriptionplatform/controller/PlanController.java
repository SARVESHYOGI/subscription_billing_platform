package com.saas.subscriptionplatform.controller;

import com.saas.subscriptionplatform.dto.PlanRequest;
import com.saas.subscriptionplatform.model.Plan;
import com.saas.subscriptionplatform.service.PlanService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/plans")
@RequiredArgsConstructor
public class PlanController {

    private final PlanService planService;

    @PostMapping
    public Plan createPlan(@RequestBody PlanRequest request) {
        return planService.createPlan(request);
    }

    @GetMapping
    public List<Plan> getPlans() {
        return planService.getPlans();
    }

    @PatchMapping("/{planId}/disable")
    public Plan disablePlan(@PathVariable UUID planId) {
        return planService.disablePlan(planId);
    }
}
