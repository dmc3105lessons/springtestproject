package ru.dmc3105.sprinttestproject.infrastructure.security;

import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.AllArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@AllArgsConstructor
public class TopAcademyGroupFilter extends OncePerRequestFilter {
    private final AuthenticationManager authenticationManager;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        var authHeader = request.getHeader("Authorization").split(" ");

        if (authHeader.length != 2)
        {
            filterChain.doFilter(request,response);
            return;
        }

        var authType = authHeader[0];
        if (!authType.equals("TopAcademy")) {
            filterChain.doFilter(request,response);
            return;
        }

        var group = authHeader[1];

        var result = authenticationManager.authenticate(TopAcademyGroupAuthenticationToken.unauthenticated(group));
        var context = SecurityContextHolder.createEmptyContext();
        context.setAuthentication(result);
        SecurityContextHolder.setContext(context);

        filterChain.doFilter(request,response);
    }
}
