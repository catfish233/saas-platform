package com.jie.saas.filter;

import com.jie.saas.common.constant.CommonConstant;
import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.MDC;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.UUID;

@Slf4j
@Component
@Order(Ordered.HIGHEST_PRECEDENCE)
public class TraceIdFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest) request;
        HttpServletResponse httpResponse = (HttpServletResponse) response;

        String traceId = httpRequest.getHeader(CommonConstant.TRACE_ID_HEADER);
        if (traceId == null || traceId.isBlank()) {
            traceId = generateTraceId();
        }

        MDC.put(CommonConstant.TRACE_ID, traceId);
        httpResponse.setHeader(CommonConstant.TRACE_ID_HEADER, traceId);

        try {
            log.debug("[请求开始] method={}, uri={}, traceId={}",
                    httpRequest.getMethod(), httpRequest.getRequestURI(), traceId);
            chain.doFilter(request, response);
            log.debug("[请求结束] method={}, uri={}, traceId={}, status={}",
                    httpRequest.getMethod(), httpRequest.getRequestURI(), traceId,
                    httpResponse.getStatus());
        } finally {
            MDC.remove(CommonConstant.TRACE_ID);
        }
    }

    private String generateTraceId() {
        return UUID.randomUUID().toString().replace("-", "").substring(0, 16);
    }
}