
package com.klef.soa.sdp.security;

import java.io.IOException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain chain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        // Allow health-check and Swagger endpoints without a JWT
        boolean isPublicEndpoint =
                path.equals("/election/")
                || path.equals("/candidate/")
                || path.startsWith("/swagger-ui")
                || path.startsWith("/v3/api-docs");

        if (isPublicEndpoint) {
            chain.doFilter(request, response);
            return;
        }

        // Read the Authorization header
        String header = request.getHeader("Authorization");

        if (header == null || !header.startsWith("Bearer ")) {
            sendErrorResponse(
                    response,
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Authorization header is missing or invalid"
            );
            return;
        }

        String token = header.substring(7).trim();

        try {
            // Validate JWT signature and expiration
            if (!jwtUtil.validateToken(token)) {
                sendErrorResponse(
                        response,
                        HttpServletResponse.SC_UNAUTHORIZED,
                        "Invalid or expired token"
                );
                return;
            }

            // Extract username and role from JWT
            String username = jwtUtil.extractUsername(token);
            String role = jwtUtil.extractRole(token);

            if (username == null || username.isBlank()
                    || role == null || role.isBlank()) {
                sendErrorResponse(
                        response,
                        HttpServletResponse.SC_UNAUTHORIZED,
                        "Invalid token claims"
                );
                return;
            }

            // Accept only roles defined by VoterService
            if (!role.equals("ROLE_ADMIN")
                    && !role.equals("ROLE_VOTER")
                    && !role.equals("ROLE_CANDIDATE")) {
                sendErrorResponse(
                        response,
                        HttpServletResponse.SC_UNAUTHORIZED,
                        "Invalid token role"
                );
                return;
            }

            // Set authenticated user in Spring Security context
            if (SecurityContextHolder.getContext()
                    .getAuthentication() == null) {

                UsernamePasswordAuthenticationToken authToken =
                        new UsernamePasswordAuthenticationToken(
                                username,
                                null,
                                List.of(new SimpleGrantedAuthority(role))
                        );

                SecurityContextHolder.getContext()
                        .setAuthentication(authToken);
            }

        } catch (Exception e) {
            SecurityContextHolder.clearContext();

            sendErrorResponse(
                    response,
                    HttpServletResponse.SC_UNAUTHORIZED,
                    "Invalid token"
            );
            return;
        }

        // Continue to the controller
        chain.doFilter(request, response);
    }

    private void sendErrorResponse(
            HttpServletResponse response,
            int status,
            String message) throws IOException {

        response.setStatus(status);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");

        response.getWriter().write(
                "{\"error\":\"Unauthorized\",\"message\":\""
                        + message + "\"}"
        );
    }
}
