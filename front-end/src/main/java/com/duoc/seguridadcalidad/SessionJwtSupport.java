package com.duoc.seguridadcalidad;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Component;

/**
 * JWT devuelto por el backend tras login: se guarda en sesión HTTP para las llamadas
 * al BFF; también se acepta el header Authorization para compatibilidad.
 */
@Component
public class SessionJwtSupport {

    public static final String SESSION_ATTR_JWT = "JWT_TOKEN";

    public String resolveToken(HttpServletRequest request) {
        String header = request.getHeader("Authorization");
        if (header != null && header.startsWith("Bearer ")) {
            return header.substring(7).trim();
        }
        HttpSession session = request.getSession(false);
        if (session == null) {
            return null;
        }
        Object token = session.getAttribute(SESSION_ATTR_JWT);
        return token != null ? token.toString() : null;
    }
}
