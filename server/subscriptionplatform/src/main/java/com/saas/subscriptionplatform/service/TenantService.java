package com.saas.subscriptionplatform.service;

import com.saas.subscriptionplatform.model.Tenant;
import com.saas.subscriptionplatform.repository.TenantRepository;
import com.saas.subscriptionplatform.util.IdGenerator;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class TenantService {
    private final TenantRepository tenantRepository;

    public Tenant createTenant(String name){

        if(tenantRepository.existsByName(name)){
            throw new RuntimeException("Tenant already exist");
        }

        Tenant tenant=new Tenant();
        tenant.setName(name);
        tenant.setApiKey(generateApiKey());
        tenant.setStatus("ACTIVE");
        return tenantRepository.save(tenant);
    }

    public Tenant suspendTenant(UUID tenantId){
        Tenant tenant=getTenantById(tenantId);
        tenant.setStatus("SUSPENDED");
        return tenantRepository.save(tenant);
    }

    public Tenant activateTenant(UUID tenantId){
        Tenant tenant=getTenantById(tenantId);
        tenant.setStatus("ACTIVE");
        return  tenantRepository.save(tenant);
    }

    public Tenant getTenantById(UUID tenantId){
        return tenantRepository.findById(tenantId).orElseThrow(()->new RuntimeException("Tenant Not Found"));
    }

    public Tenant getTenantByApiKey(String apiKey){
        return tenantRepository.findByApiKey(apiKey).orElseThrow(()->new RuntimeException("Invalid Api Key"));
    }

    @NotNull
    private String generateApiKey(){
        return "tenant_"+UUID.randomUUID();
    }


}
