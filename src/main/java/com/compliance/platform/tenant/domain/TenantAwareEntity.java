package com.compliance.platform.tenant.domain;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.PrePersist;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.Filter;
import org.hibernate.annotations.FilterDef;
import org.hibernate.annotations.ParamDef;
import com.compliance.platform.tenant.TenantContext;

import java.util.UUID;

/**
 * Base entity for all tenant-aware entities.
 * Provides automatic tenant ID population and Hibernate filtering.
 */
@Getter
@Setter
@MappedSuperclass
@FilterDef(name = "tenantFilter", parameters = @ParamDef(name = "tenantId", type = UUID.class), defaultCondition = "tenant_id = :tenantId")
@Filter(name = "tenantFilter")
public abstract class TenantAwareEntity extends BaseEntity {

    @Column(name = "tenant_id", nullable = false, updatable = false)
    private UUID tenantId;

    @PrePersist
    protected void prePersist() {
        if (this.tenantId == null) {
            this.tenantId = TenantContext.getCurrentTenantUUID();
        }
    }
}
