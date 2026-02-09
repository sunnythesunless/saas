package com.compliance.platform.tenant;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

/**
 * Filter that extracts tenant ID from request headers and populates
 * TenantContext.
 * Runs after JWT authentication filter which may also set the tenant from token
 * claims.
 */
@Slf4j
@Component
@Order(2) // After JWT filter
public class TenantFilter extends OncePerRequestFilter {

    private static final String TENANT_HEADER = "X-Tenant-ID";

    @Override
    protected void doFilterInternal(HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain) throws ServletException, IOException {
        try {
            // Check if tenant was already set by JWT filter
            if (TenantContext.getCurrentTenant() == null) {
                String tenantId = request.getHeader(TENANT_HEADER);
                if (tenantId != null && !tenantId.isBlank()) {
                    log.debug("Setting tenant from header: {}", tenantId);
                    TenantContext.setCurrentTenant(tenantId);
                }
            }

            filterChain.doFilter(request, response);
        } finally {
            // Always clear the context after request processing
            TenantContext.clear();
        }
    }

    @Override
    protected boolean shouldNotFilter(HttpServletRequest request) {
        String path = request.getServletPath();
        // Skip tenant filter for public endpoints
        return path.startsWith("/api/v1/auth/") ||
                path.startsWith("/swagger-ui") ||
                path.startsWith("/api-docs") ||
                path.startsWith("/actuator");
    }
}
