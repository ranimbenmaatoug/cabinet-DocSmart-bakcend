package com.stage.cabinet.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;

import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.stage.cabinet.service.JwtService;

import java.io.IOException;
import java.util.List;

@Component
public class JwtAuthenticationFilter
        extends OncePerRequestFilter {

    private final JwtService jwtService;

    public JwtAuthenticationFilter(
            JwtService jwtService) {

        this.jwtService = jwtService;
    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String authorizationHeader =
                request.getHeader("Authorization");

        System.out.println("==============================");
        System.out.println("URL : " + request.getRequestURI());
        System.out.println(
                "Authorization présent : "
                + (authorizationHeader != null)
        );

        if (
            authorizationHeader == null ||
            !authorizationHeader.startsWith("Bearer ")
        ) {

            System.out.println("Aucun JWT");

            filterChain.doFilter(
                    request,
                    response
            );

            return;
        }

        String token =
                authorizationHeader.substring(7);

        try {

            boolean tokenValide =
                    jwtService.isTokenValid(token);

            System.out.println(
                    "Token valide : "
                    + tokenValide
            );

            if (tokenValide) {

                String email =
                        jwtService.extractEmail(token);

                String role =
                        jwtService.extractRole(token);

                System.out.println(
                        "EMAIL : "
                        + email
                );

                System.out.println(
                        "ROLE EXTRAIT : "
                        + role
                );

                SimpleGrantedAuthority authority =
                        new SimpleGrantedAuthority(
                                "ROLE_" + role
                        );

                System.out.println(
                        "AUTHORITY CREEE : "
                        + authority.getAuthority()
                );

                UsernamePasswordAuthenticationToken authentication =
                        new UsernamePasswordAuthenticationToken(
                                email,
                                null,
                                List.of(authority)
                        );

                SecurityContextHolder
                        .getContext()
                        .setAuthentication(
                                authentication
                        );

                System.out.println(
                        "AUTHENTIFICATION CREEE : "
                        + SecurityContextHolder
                                .getContext()
                                .getAuthentication()
                );
            }

        } catch (Exception e) {

            System.out.println(
                    "JWT invalide : "
                    + e.getMessage()
            );
        }

        filterChain.doFilter(
                request,
                response
        );
    }
}