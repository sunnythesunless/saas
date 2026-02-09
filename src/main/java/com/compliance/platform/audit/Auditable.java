package com.compliance.platform.audit;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Annotation to mark methods for audit logging.
 * Used by AuditAspect to intercept and log actions.
 */
@Target(ElementType.METHOD)
@Retention(RetentionPolicy.RUNTIME)
public @interface Auditable {

    /**
     * The action being performed (e.g., "DOCUMENT_UPLOADED", "USER_CREATED")
     */
    String action();

    /**
     * The type of entity being affected
     */
    String entityType() default "";
}
