package com.common.scaffold.starter.auth.security;

import com.common.scaffold.core.auth.PermissionProvider;
import com.common.scaffold.core.auth.TokenStore;
import com.common.scaffold.starter.auth.config.AuthProperties;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class AuthTokenService {

    private static final String TOKEN_USER_PREFIX = "AUTH:TOKEN:";

    private final TokenStore tokenStore;
    private final PermissionProvider permissionProvider;
    private final AuthProperties authProperties;

    public AuthTokenService(TokenStore tokenStore,
                            PermissionProvider permissionProvider,
                            AuthProperties authProperties) {
        this.tokenStore = tokenStore;
        this.permissionProvider = permissionProvider;
        this.authProperties = authProperties;
    }

    public AuthenticatedUser authenticate(String token) {
        if (token == null || token.trim().isEmpty()) {
            return null;
        }
        String normalized = token.trim();
        String userId = tokenStore.getString(tokenKey(normalized));
        if (userId == null || userId.trim().isEmpty()) {
            return null;
        }

        long timeoutSeconds = authProperties.getDefaultTimeoutSeconds();
        tokenStore.updateTimeout(tokenKey(normalized), timeoutSeconds);

        List<String> roles = normalize(permissionProvider.loadRoles(userId));
        List<String> permissions = normalize(permissionProvider.loadPermissions(userId));

        Set<GrantedAuthority> authorities = new LinkedHashSet<>();
        for (String role : roles) {
            authorities.add(new SimpleGrantedAuthority("ROLE_" + role));
        }
        for (String permission : permissions) {
            authorities.add(new SimpleGrantedAuthority(permission));
            authorities.add(new SimpleGrantedAuthority("PERM_" + permission));
        }

        return new AuthenticatedUser(userId, normalized, roles, permissions, new ArrayList<>(authorities));
    }

    public void storeToken(String token, String userId, long timeoutSeconds) {
        if (token == null || token.trim().isEmpty() || userId == null || userId.trim().isEmpty()) {
            return;
        }
        long timeout = timeoutSeconds > 0 ? timeoutSeconds : authProperties.getDefaultTimeoutSeconds();
        tokenStore.setString(tokenKey(token.trim()), userId, timeout);
    }

    public void deleteToken(String token) {
        if (token == null || token.trim().isEmpty()) {
            return;
        }
        tokenStore.delete(tokenKey(token.trim()));
    }

    public String resolveToken(String headerValue, String cookieValue) {
        String token = extractBearerToken(headerValue);
        if (token != null) {
            return token;
        }
        if (cookieValue == null || cookieValue.trim().isEmpty()) {
            return null;
        }
        return cookieValue.trim();
    }

    private String extractBearerToken(String headerValue) {
        if (headerValue == null || headerValue.trim().isEmpty()) {
            return null;
        }
        String value = headerValue.trim();
        String prefix = "Bearer ";
        if (value.regionMatches(true, 0, prefix, 0, prefix.length())) {
            String token = value.substring(prefix.length()).trim();
            return token.isEmpty() ? null : token;
        }
        return value;
    }

    private String tokenKey(String token) {
        return TOKEN_USER_PREFIX + token;
    }

    private List<String> normalize(List<String> source) {
        if (source == null || source.isEmpty()) {
            return Collections.emptyList();
        }
        List<String> values = new ArrayList<>();
        for (String item : source) {
            if (item == null) {
                continue;
            }
            String value = item.trim();
            if (value.isEmpty()) {
                continue;
            }
            values.add(value);
        }
        return values;
    }

    public static class AuthenticatedUser {
        private final String userId;
        private final String token;
        private final List<String> roles;
        private final List<String> permissions;
        private final List<GrantedAuthority> authorities;

        public AuthenticatedUser(String userId,
                                 String token,
                                 List<String> roles,
                                 List<String> permissions,
                                 List<GrantedAuthority> authorities) {
            this.userId = userId;
            this.token = token;
            this.roles = roles;
            this.permissions = permissions;
            this.authorities = authorities;
        }

        public String getUserId() {
            return userId;
        }

        public String getToken() {
            return token;
        }

        public List<String> getRoles() {
            return roles;
        }

        public List<String> getPermissions() {
            return permissions;
        }

        public List<GrantedAuthority> getAuthorities() {
            return authorities;
        }
    }
}
