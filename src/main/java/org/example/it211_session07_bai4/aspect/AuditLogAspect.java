package org.example.it211_session07_bai4.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterThrowing;
import org.aspectj.lang.annotation.Aspect;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class AuditLogAspect {

    private static final Logger logger = LoggerFactory.getLogger(AuditLogAspect.class);

    @AfterThrowing(pointcut = "execution(* org.example.edupath.service.*.*(..))", throwing = "ex")
    public void logExceptionSecretly(JoinPoint joinPoint, Throwable ex) {

        String methodName = joinPoint.getSignature().toShortString();

        logger.error(" [AUDIT LOG] Lỗi phát sinh tại hàm: {}", methodName);
        logger.error(" [AUDIT LOG] Chi tiết nguyên nhân: {}", ex.getMessage());
    }
}