package com.andresmelo.products_service.config;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class ApiKeyFilter implements Filter {
    @Value("${internal.api.key}")
    private String internalApiKey;

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest r = (HttpServletRequest) req;
        HttpServletResponse response = (HttpServletResponse) res;
        String key = r.getHeader("X-API-KEY");
        if (r.getMethod().equals("GET")) {
            chain.doFilter(req, res);
            return;
        }
        if (key == null || !key.equals(internalApiKey)) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            response.setContentType("application/vnd.api+json");
            String jsonError = "{\"errors\": [{\"status\": \"401\", \"title\": \"Unauthorized\", \"detail\": \"API Key inválida o faltante para operaciones de escritura.\"}]}";

            response.getWriter().write(jsonError);
            return;
        }
        chain.doFilter(req, res);
    }
}
