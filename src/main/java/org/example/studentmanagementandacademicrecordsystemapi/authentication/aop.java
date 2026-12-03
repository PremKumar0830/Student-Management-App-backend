package org.example.studentmanagementandacademicrecordsystemapi.authentication;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Audit;
import org.example.studentmanagementandacademicrecordsystemapi.entity.Log;
import org.example.studentmanagementandacademicrecordsystemapi.pointcuts.Auditable;
import org.example.studentmanagementandacademicrecordsystemapi.repository.AuditRepository;
import org.example.studentmanagementandacademicrecordsystemapi.repository.LogRepository;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Slf4j
@Aspect
@Component
public class aop {

    private final AuditRepository auditRepository;
    private final LogRepository logRepository;

    public aop(AuditRepository auditRepository, LogRepository logRepository) {
        this.auditRepository = auditRepository;
        this.logRepository = logRepository;
    }

    @Around("org.example.studentmanagementandacademicrecordsystemapi.pointcuts.CommonPointcuts.serviceLayerExecution()")
    public Object logExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long start = System.currentTimeMillis();
        String methodName = joinPoint.getSignature().toShortString();
        try {
            Object result = joinPoint.proceed();
            long elapsed = System.currentTimeMillis() - start;
            log.info("[AOP-PERF] {} executed in {} ms", methodName, elapsed);
            logRepository.save(new Log(methodName, elapsed, "SUCCESS"));
            return result;
        } catch (Throwable ex) {
            long elapsed = System.currentTimeMillis() - start;
            log.error("[AOP-ERROR] {} failed after {} ms: {}", methodName, elapsed, ex.getMessage());
            logRepository.save(new Log(methodName, elapsed, "FAILED: " + ex.getClass().getSimpleName()));
            throw ex;
        }
    }

    @Around("org.example.studentmanagementandacademicrecordsystemapi.pointcuts.CommonPointcuts.auditableMethods(auditable)")
    public Object auditAction(ProceedingJoinPoint joinPoint, Auditable auditable) throws Throwable {
        Object result = joinPoint.proceed();
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String user = (auth != null && auth.isAuthenticated()) ? auth.getName() : "SYSTEM";

        Audit audit = new Audit(
                auditable.action(),
                user,
                auditable.entity(),
                "Executed " + joinPoint.getSignature().getName()
        );
        auditRepository.save(audit);
        return result;
    }
}