package com.jie.saas.infrastructure.aspect;

import com.jie.saas.common.constant.CommonConstant;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.MDC;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.stream.Collectors;

@Slf4j
@Aspect
@Component
public class OperationLogAspect {

    @Pointcut("@within(org.springframework.web.bind.annotation.RestController)")
    public void restController() {}

    @Around("restController()")
    public Object around(ProceedingJoinPoint joinPoint) throws Throwable {
        Instant start = Instant.now();
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        String methodName = signature.getDeclaringType().getSimpleName() + "." + signature.getName();

        String traceId = MDC.get(CommonConstant.TRACE_ID);
        Object[] args = joinPoint.getArgs();
        String params = Arrays.stream(args)
                .map(arg -> arg == null ? "null" : arg.getClass().getSimpleName())
                .collect(Collectors.joining(", "));

        log.info("[操作日志] [{}] 方法={}, 参数=[{}]", traceId, methodName, params);

        try {
            Object result = joinPoint.proceed();
            long cost = Duration.between(start, Instant.now()).toMillis();
            log.info("[操作日志] [{}] 方法={}, 耗时={}ms, 结果=success", traceId, methodName, cost);
            return result;
        } catch (Exception e) {
            long cost = Duration.between(start, Instant.now()).toMillis();
            log.error("[操作日志] [{}] 方法={}, 耗时={}ms, 异常={}", traceId, methodName, cost, e.getClass().getSimpleName());
            throw e;
        }
    }
}