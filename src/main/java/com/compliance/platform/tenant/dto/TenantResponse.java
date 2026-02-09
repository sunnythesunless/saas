package com.compliance.platform.tenant.dto;

import com.compliance.platform.tenant.domain.Tenant;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;
import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TenantResponse {

    private UUID id;
    private String name;
    private String subdomain;
    private Tenant.TenantStatus status;
    private Instant createdAt;
    private Instant updatedAt;
}
