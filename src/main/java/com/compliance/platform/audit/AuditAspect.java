package com.compliance.platform.audit;

import com.compliance.platform.audit.domain.AuditLog;
import com.compliance.platform.audit.repository.AuditLogRepository;

import com.compliance.platform.tenant.TenantContext;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;

import org.springframework.scheduling.annotation.Async;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.UUID;

@Slf4j
@Aspect
@Component
@RequiredArgsConstructor
public class AuditAspect {

    private final AuditLogRepository auditLogRepository;
    private final ObjectMapper objectMapper;

    @Around("@annotation(auditable)")
    public Object auditMethod(ProceedingJoinPoint joinPoint, Auditable auditable) throws Throwable {
        UUID tenantId = TenantContext.getCurrentTenantUUID();
        UUID userId = extractUserId();
        String ipAddress = extractIpAddress();
        String userAgent = extractUserAgent();

        // Capture previous state if needed (for updates)
        // This is a simplified version - in production, you'd capture entity state

        Object result = joinPoint.proceed();

        // Log asynchronously to not block the main thread
        saveAuditLogAsync(
                tenantId,
                userId,
                auditable.action(),
                auditable.entityType(),
                extractEntityId(result),
                null, // previousState
                serializeToJson(result),
                ipAddress,
                userAgent);

        return result;
    }

    @Async
    public void saveAuditLogAsync(UUID tenantId, UUID userId, String action,
            String entityType, UUID entityId,
            String previousState, String newState,
            String ipAddress, String userAgent) {
        try {
            AuditLog auditLog = AuditLog.builder()
                    .tenantId(tenantId)
                    .userId(userId)
                    .action(action)
                    .entityType(entityType.isEmpty() ? "UNKNOWN" : entityType)
                    .entityId(entityId)
                    .previousState(previousState)
                    .newState(newState)
                    .ipAddress(ipAddress)
                    .userAgent(userAgent)
                    .build();

            auditLogRepository.save(auditLog);
            log.debug("Audit log saved: {} - {}", action, entityType);
        } catch (Exception e) {
            log.error("Failed to save audit log: {}", e.getMessage());
        }
    }

    private UUID extractUserId() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.getPrincipal() instanceof com.compliance.platform.user.domain.User user) {
            return user.getId();
        }
        return null;
    }

    private String extractIpAddress() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs != null) {
            HttpServletRequest request = attrs.getRequest();
            String xForwardedFor = request.getHeader("X-Forwarded-For");
            if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
                return xForwardedFor.split(",")[0].trim();
            }
            return request.getRemoteAddr();
        }
        return null;
    }

    private String extractUserAgent() {
        ServletRequestAttributes attrs = (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();
        if (attrs != null) {
            return attrs.getRequest().getHeader("User-Agent");
        }
        return null;
    }

    private UUID extractEntityId(Object result) {
        // Try to extract ID from common response patterns
        if (result == null)
            return null;

        try {
            var idMethod = result.getClass().getMethod("getId");
            Object id = idMethod.invoke(result);
            if (id instanceof UUID) {
                return (UUID) id;
            } else if (id != null) {
                return UUID.fromString(id.toString());
            }
        } catch (Exception e) {
            // Entity doesn't have getId method
        }
        return null;
    }

    private String serializeToJson(Object obj) {
        if (obj == null)
            return null;
        try {
            return objectMapper.writeValueAsString(obj);
        } catch (JsonProcessingException e) {
            log.warn("Failed to serialize object for audit: {}", e.getMessage());
            return null;
        }
    }
}
