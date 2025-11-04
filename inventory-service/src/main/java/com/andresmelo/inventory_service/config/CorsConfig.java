package com.andresmelo.inventory_service.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.Ordered;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import jakarta.servlet.*;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@Component
@Order(Ordered.HIGHEST_PRECEDENCE) // ¡Muy importante para ganar al filtro de seguridad!
public class CorsConfig implements Filter {

    // 1. Lee los orígenes como un Array
    @Value("${app.cors.allowed-origins}")
    private String[] allowedOrigins;

    public CorsConfig() {
    }

    @Override
    public void doFilter(ServletRequest req, ServletResponse res, FilterChain chain) throws IOException, ServletException {
        HttpServletResponse response = (HttpServletResponse) res;
        HttpServletRequest request = (HttpServletRequest) req;

        // --- INICIO DE LA CORRECCIÓN ---
        // Comprueba de dónde viene la petición
        String originHeader = request.getHeader("Origin");
        List<String> originsList = Arrays.asList(allowedOrigins);

        // 2. Comprueba si el origen de la petición SÍ está en tu lista de permitidos
        if (originsList.contains(originHeader)) {
            response.setHeader("Access-Control-Allow-Origin", originHeader);
        }
        // --- FIN DE LA CORRECCIÓN ---

        response.setHeader("Access-Control-Allow-Methods", "POST, GET, PUT, OPTIONS, DELETE, PATCH");
        response.setHeader("Access-Control-Max-Age", "3600");

        // 3. Sé explícito con los headers que permites (incluyendo tu X-API-Key)
        response.setHeader("Access-Control-Allow-Headers",
                "Content-Type, Authorization, X-API-Key, Access-Control-Request-Headers, Origin");

        response.setHeader("Access-Control-Allow-Credentials", "true");

        // 4. Tu lógica de OPTIONS (que estaba perfecta)
        // Esto responde OK a la petición "preflight" ANTES de que llegue al filtro de seguridad
        if ("OPTIONS".equalsIgnoreCase(request.getMethod())) {
            response.setStatus(HttpServletResponse.SC_OK);
        } else {
            chain.doFilter(req, res); // Deja pasar las peticiones GET, POST, etc.
        }
    }

    @Override
    public void init(FilterConfig filterConfig) {
    }

    @Override
    public void destroy() {
    }
}