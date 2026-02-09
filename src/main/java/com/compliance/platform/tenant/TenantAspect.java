package com.compliance.platform.tenant;

import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.hibernate.Session;
import org.springframework.stereotype.Component;

/**
 * AOP Aspect to enable Hibernate tenant filter before JPA repository methods.
 */
@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class TenantAspect {

    private final EntityManager entityManager;

    @Before("execution(* com.compliance.platform..repository..*(..))")
    public void enableTenantFilter() {
        java.util.UUID tenantId = TenantContext.getCurrentTenantUUID();
        if (tenantId != null) {
            Session session = entityManager.unwrap(Session.class);
            if (session.getEnabledFilter("tenantFilter") == null) {
                session.enableFilter("tenantFilter")
                        .setParameter("tenantId", tenantId);
                log.trace("Enabled tenant filter for tenant: {}", tenantId);
            }
        }
    }
}
