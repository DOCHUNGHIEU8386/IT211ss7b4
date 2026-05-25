package com.example.it211ss7b4.aspect;

import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

@Aspect
@Component
@Slf4j
public class AuditLogAspect {

    @AfterThrowing(
            pointcut =
                    "execution(* com.example.elearning.service..*(..))",
            throwing = "exception"
    )
    public void logServiceError(
            JoinPoint joinPoint,
            Exception exception
    ) {

        log.error(
                "SERVICE ERROR tại method: {} | message: {}",
                joinPoint.getSignature().getName(),
                exception.getMessage()
        );
    }
}