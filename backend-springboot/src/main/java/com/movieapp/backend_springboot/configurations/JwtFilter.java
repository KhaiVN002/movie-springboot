package com.movieapp.backend_springboot.configurations;

import com.nimbusds.jwt.JWTClaimsSet;
import com.movieapp.backend_springboot.utils.JwtUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpHeaders;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class JwtFilter extends OncePerRequestFilter {

    JwtUtil jwtUtil;

    private boolean match(String pattern, String path) {
        String regex = pattern.replace("/**", "(/.*)?");
        return Pattern.matches(regex, path);
    }

    private boolean isPublicEndpoint(HttpServletRequest request) {
        String path = request.getServletPath();
        String method = request.getMethod();

        if ("GET".equalsIgnoreCase(method)) {
            for (String endpoint : SecurityConfig.PUBLIC_GET_ENDPOINTS) {
                if (match(endpoint, path)) return true;
            }
        }

        if ("POST".equalsIgnoreCase(method)) {
            for (String endpoint : SecurityConfig.PUBLIC_POST_ENDPOINTS) {
                if (match(endpoint, path)) return true;
            }
        }

        return false;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain
    ) throws ServletException, IOException {

        // ✅ PUBLIC → bỏ qua
        if (isPublicEndpoint(request)) {
            filterChain.doFilter(request, response);
            return;
        }

        String authHeader = request.getHeader(HttpHeaders.AUTHORIZATION);

        // ❗ Nếu không có token → KHÔNG throw lỗi nữa
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        String token = authHeader.substring(7);

        try {
            if (jwtUtil.verifyToken(token)) {
                JWTClaimsSet claims = jwtUtil.getClaimSetFromToken(token);

                Long userId = Long.valueOf(claims.getSubject());

                String scope = claims.getClaim("scope").toString();
                List<String> roles = List.of(scope.replace("ROLE_", "").split(" "));

                List<SimpleGrantedAuthority> authorities = roles.stream()
                        .map(SimpleGrantedAuthority::new)
                        .collect(Collectors.toList());

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(userId, null, authorities);

                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
        } catch (Exception e) {
            // ❗ Token lỗi → bỏ qua, không crash
        }

        filterChain.doFilter(request, response);
    }
}