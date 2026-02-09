package com.compliance.platform.tenant.domain;

import jakarta.persistence.*;
import lombok.*;

/**
 * Tenant entity representing an organization/company in the multi-tenant
 * system.
 */
@Entity
@Table(name = "tenants")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Tenant extends BaseEntity {

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String subdomain;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    @Builder.Default
    private TenantStatus status = TenantStatus.ACTIVE;

    public enum TenantStatus {
        ACTIVE,
        SUSPENDED,
        PENDING
    }
}
