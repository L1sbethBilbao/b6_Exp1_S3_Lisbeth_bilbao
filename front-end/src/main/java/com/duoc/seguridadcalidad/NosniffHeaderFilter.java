package com.duoc.seguridadcalidad;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

/**
 * Asegura X-Content-Type-Options: nosniff en respuestas donde no llega el HeaderWriter
 * de Security (p. ej. algunos recursos estáticos), como reporta ZAP en {@code *.css}.
 */
@Component
@Order(1)
public class NosniffHeaderFilter implements Filter {

    private static final String X_CONTENT_TYPE_OPTIONS = "X-Content-Type-Options";

    @Override
    public void doFilter(jakarta.servlet.ServletRequest request, jakarta.servlet.ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        if (response instanceof HttpServletResponse httpResponse) {
            if (!httpResponse.containsHeader(X_CONTENT_TYPE_OPTIONS)) {
                httpResponse.setHeader(X_CONTENT_TYPE_OPTIONS, "nosniff");
            }
        }
        chain.doFilter(request, response);
    }
}
