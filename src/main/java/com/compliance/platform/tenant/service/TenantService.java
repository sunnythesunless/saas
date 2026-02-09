package com.compliance.platform.tenant.service;

import com.compliance.platform.common.exception.BusinessException;
import com.compliance.platform.common.exception.ResourceNotFoundException;
import com.compliance.platform.tenant.domain.Tenant;
import com.compliance.platform.tenant.dto.CreateTenantRequest;
import com.compliance.platform.tenant.dto.TenantResponse;
import com.compliance.platform.tenant.mapper.TenantMapper;
import com.compliance.platform.tenant.repository.TenantRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class TenantService {

    private final TenantRepository tenantRepository;
    private final TenantMapper tenantMapper;

    @Transactional
    public TenantResponse createTenant(CreateTenantRequest request) {
        log.info("Creating tenant with subdomain: {}", request.getSubdomain());

        if (tenantRepository.existsBySubdomain(request.getSubdomain())) {
            throw new BusinessException(
                    "Subdomain already exists: " + request.getSubdomain(),
                    "SUBDOMAIN_EXISTS",
                    HttpStatus.CONFLICT);
        }

        Tenant tenant = tenantMapper.toEntity(request);
        tenant = tenantRepository.save(tenant);

        log.info("Created tenant: {} with ID: {}", tenant.getName(), tenant.getId());
        return tenantMapper.toResponse(tenant);
    }

    @Cacheable(value = "tenants", key = "#id")
    @Transactional(readOnly = true)
    public TenantResponse getTenantById(UUID id) {
        Tenant tenant = tenantRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant", id));
        return tenantMapper.toResponse(tenant);
    }

    @Cacheable(value = "tenants", key = "#subdomain")
    @Transactional(readOnly = true)
    public TenantResponse getTenantBySubdomain(String subdomain) {
        Tenant tenant = tenantRepository.findBySubdomain(subdomain)
                .orElseThrow(() -> new ResourceNotFoundException("Tenant not found with subdomain: " + subdomain));
        return tenantMapper.toResponse(tenant);
    }

    @Transactional(readOnly = true)
    public List<TenantResponse> getAllTenants() {
        return tenantRepository.findAll().stream()
                .map(tenantMapper::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public boolean validateTenant(String tenantId) {
        try {
            UUID uuid = UUID.fromString(tenantId);
            return tenantRepository.existsById(uuid);
        } catch (IllegalArgumentException e) {
            return false;
        }
    }
}
