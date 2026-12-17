package ru.dmc3105.sprinttestproject.infrastructure.security;

import org.jspecify.annotations.Nullable;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;
import java.util.Collections;

public class TopAcademyGroupAuthenticationToken extends AbstractAuthenticationToken {
    private final @Nullable String principal;
    private @Nullable String credentials;

    // До аутентификации: группа выступает как секрет (credentials)
    private TopAcademyGroupAuthenticationToken(String groupCredentials) {
        super(Collections.emptyList());
        this.principal = null;
        this.credentials = groupCredentials;
        setAuthenticated(false);
    }

    // После аутентификации: группа становится идентификатором субъекта (principal)
    private TopAcademyGroupAuthenticationToken(String groupPrincipal, Collection<? extends GrantedAuthority> authorities) {
        super(authorities);
        this.principal = groupPrincipal;
        this.credentials = null;
        super.setAuthenticated(true);
    }

    public static TopAcademyGroupAuthenticationToken unauthenticated(String groupCredentials) {
        return new TopAcademyGroupAuthenticationToken(groupCredentials);
    }

    public static TopAcademyGroupAuthenticationToken authenticated(String groupPrincipal, Collection<? extends GrantedAuthority> authorities) {
        return new TopAcademyGroupAuthenticationToken(groupPrincipal, authorities);
    }

    @Override
    public @Nullable Object getCredentials() {
        return credentials;
    }

    @Override
    public @Nullable Object getPrincipal() {
        return principal;
    }

    @Override
    public void eraseCredentials() {
        super.eraseCredentials();
        this.credentials = null;
    }
}
