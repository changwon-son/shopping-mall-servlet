package com.nhnacademy.jdbc.web;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;

import java.io.IOException;
import java.util.Collections;
import java.util.Enumeration;

@WebFilter(urlPatterns = "/*")
@Slf4j
public class RequestLoggingFilter implements Filter {

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        long start = System.currentTimeMillis();
        HttpServletRequest req = (HttpServletRequest) request;

        StringBuilder params = new StringBuilder();
        Enumeration<String> names = req.getParameterNames();
        for (String name : Collections.list(names)) {
            params.append(name).append("=").append(req.getParameter(name)).append(" ");
        }

        log.info("REQ {} {} params=[{}]", req.getMethod(), req.getRequestURI(), params.toString().trim());
        try {
            chain.doFilter(request, response);
        } finally {
            long tookMs = System.currentTimeMillis() - start;
            log.info("RES {} {} took={}ms", req.getMethod(), req.getRequestURI(), tookMs);
        }
    }
}


