package com.common.scaffold.starter.auth.security;

import com.common.scaffold.starter.auth.config.AuthProperties;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

public class AuthTokenAuthenticationFilter extends OncePerRequestFilter {

    private final AuthTokenService authTokenService;
    private final AuthProperties authProperties;

    public AuthTokenAuthenticationFilter(AuthTokenService authTokenService,
                                         AuthProperties authProperties) {
        this.authTokenService = authTokenService;
        this.authProperties = authProperties;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain) throws ServletException, IOException {
        try {
            String headerToken = request.getHeader(authProperties.getTokenHeader());
            String cookieToken = resolveCookieToken(request, authProperties.getTokenName());
            String token = authTokenService.resolveToken(headerToken, cookieToken);

            AuthTokenService.AuthenticatedUser user = authTokenService.authenticate(token);
            if (user != null) {
                AuthTokenAuthentication authentication =
                        new AuthTokenAuthentication(user.getUserId(), user.getToken(), user.getAuthorities());
                SecurityContextHolder.getContext().setAuthentication(authentication);
            }
            filterChain.doFilter(request, response);
        } finally {
            SecurityContextHolder.clearContext();
        }
    }

    private String resolveCookieToken(HttpServletRequest request, String tokenName) {
        Cookie[] cookies = request.getCookies();
        if (cookies == null || cookies.length == 0) {
            return null;
        }
        for (Cookie cookie : cookies) {
            if (cookie == null) {
                continue;
            }
            if (tokenName.equals(cookie.getName())) {
                return cookie.getValue();
            }
        }
        return null;
    }
}
