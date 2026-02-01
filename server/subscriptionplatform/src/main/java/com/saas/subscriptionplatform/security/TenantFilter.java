package com.saas.subscriptionplatform.security;

import com.saas.subscriptionplatform.model.Tenant;
import com.saas.subscriptionplatform.service.TenantService;
import com.saas.subscriptionplatform.util.TenantContext;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class TenantFilter extends OncePerRequestFilter {
    private static final String API_KEY_HEADER="X-API_KEY";
    private final TenantService tenantService;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException{
        String apiKey=request.getHeader(API_KEY_HEADER);
        String path=request.getRequestURI();
        if (path.startsWith("/tenants") || path.startsWith("/auth")) {
            filterChain.doFilter(request, response);
            return;
        }
        if (apiKey == null || apiKey.isBlank()) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Missing API Key");
            return;
        }
        Tenant tenant;
        try {
            tenant = tenantService.getTenantByApiKey(apiKey);
        } catch (Exception ex) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.getWriter().write("Invalid API Key");
            return;
        }

        if (!"ACTIVE".equalsIgnoreCase(tenant.getStatus())) {
            response.setStatus(HttpServletResponse.SC_FORBIDDEN);
            response.getWriter().write("Tenant is suspended");
            return;
        }
        TenantContext.setTenantId(tenant.getId());

        try {
            filterChain.doFilter(request, response);
        } finally {
            TenantContext.clear();
        }
    }
}
