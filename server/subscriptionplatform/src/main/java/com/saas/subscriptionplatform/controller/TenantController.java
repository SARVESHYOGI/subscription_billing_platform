package com.saas.subscriptionplatform.controller;

import com.saas.subscriptionplatform.model.Tenant;
import com.saas.subscriptionplatform.service.TenantService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/tenants")
@RequiredArgsConstructor
public class TenantController {
    private final TenantService tenantService;

    @PostMapping
    public Tenant createTenant(@RequestParam String name){
        return tenantService.createTenant(name);
    }

    @PatchMapping("/{tenantId}/suspend")
    public Tenant suspendTenant(@PathVariable UUID tenantId){
        return tenantService.suspendTenant(tenantId);
    }

    @PatchMapping("/{tenantId}/activate")
    public Tenant activateTenant(@PathVariable UUID tenantId){
        return tenantService.activateTenant(tenantId);
    }

}
