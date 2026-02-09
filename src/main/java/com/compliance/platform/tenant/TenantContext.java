package com.compliance.platform.tenant;

import lombok.extern.slf4j.Slf4j;

/**
 * ThreadLocal holder for the current tenant context.
 * Set by TenantFilter early in the request lifecycle.
 */
@Slf4j
public final class TenantContext {

    private static final ThreadLocal<String> CURRENT_TENANT = new ThreadLocal<>();

    private TenantContext() {
        // Utility class
    }

    public static void setCurrentTenant(String tenantId) {
        log.debug("Setting tenant context: {}", tenantId);
        CURRENT_TENANT.set(tenantId);
    }

    public static String getCurrentTenant() {
        return CURRENT_TENANT.get();
    }

    public static java.util.UUID getCurrentTenantUUID() {
        String tenant = CURRENT_TENANT.get();
        return tenant != null ? java.util.UUID.fromString(tenant) : null;
    }

    public static String requireCurrentTenant() {
        String tenant = CURRENT_TENANT.get();
        if (tenant == null) {
            throw new IllegalStateException("No tenant context set");
        }
        return tenant;
    }

    public static void clear() {
        log.debug("Clearing tenant context");
        CURRENT_TENANT.remove();
    }
}
