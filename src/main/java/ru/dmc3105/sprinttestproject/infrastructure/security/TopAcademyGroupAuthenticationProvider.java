package ru.dmc3105.sprinttestproject.infrastructure.security;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.Objects;

@Component
public class TopAcademyGroupAuthenticationProvider implements AuthenticationProvider {
    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String group = (String) authentication.getCredentials();

        if (Objects.equals(group, "PV411")) {
            return TopAcademyGroupAuthenticationToken.authenticated(group, Collections.emptyList());
        } else {
            throw new BadCredentialsException("Bad credentials");
        }
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return authentication.isAssignableFrom(TopAcademyGroupAuthenticationToken.class);
    }
}
