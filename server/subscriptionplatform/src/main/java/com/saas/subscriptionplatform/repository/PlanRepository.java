package com.saas.subscriptionplatform.repository;

import com.saas.subscriptionplatform.model.Plan;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface PlanRepository extends JpaRepository<Plan, UUID> {

    List<Plan> findByTenantId(UUID tenantId);
}