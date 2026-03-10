package com.common.scaffold.starter.auth.config;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.common.scaffold.common.exception.ErrorCodeEnum;
import com.common.scaffold.common.response.BaseResponse;
import com.common.scaffold.core.auth.AccessRateLimitProvider;
import com.common.scaffold.core.auth.LoginFailLimitProvider;
import com.common.scaffold.core.auth.PermissionProvider;
import com.common.scaffold.core.auth.TokenStore;
import com.common.scaffold.starter.auth.interceptor.AccessRateLimitInterceptor;
import com.common.scaffold.starter.auth.provider.EmptyPermissionProvider;
import com.common.scaffold.starter.auth.provider.InMemoryAccessRateLimitProvider;
import com.common.scaffold.starter.auth.provider.InMemoryLoginFailLimitProvider;
import com.common.scaffold.starter.auth.security.AuthTokenAuthenticationFilter;
import com.common.scaffold.starter.auth.security.AuthTokenService;
import com.common.scaffold.starter.auth.security.LoginFailLimitService;
import com.common.scaffold.starter.auth.store.HybridTokenStore;
import com.common.scaffold.starter.auth.store.InMemoryTokenStore;
import com.common.scaffold.starter.auth.store.RedisTokenStore;
import org.springframework.boot.autoconfigure.condition.ConditionalOnBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.http.MediaType;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;
import org.springframework.security.config.annotation.web.configurers.ExpressionUrlAuthorizationConfigurer;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Configuration
@EnableConfigurationProperties(AuthProperties.class)
@ConditionalOnProperty(prefix = "common.auth", name = "enabled", havingValue = "true", matchIfMissing = true)
public class AuthStarterAutoConfiguration {

    private final ObjectMapper objectMapper = new ObjectMapper();

    @Bean
    @ConditionalOnProperty(prefix = "common.auth", name = "store-type", havingValue = "memory", matchIfMissing = true)
    public TokenStore inMemoryTokenStore() {
        return new InMemoryTokenStore();
    }

    @Bean
    @ConditionalOnBean({StringRedisTemplate.class, RedisTemplate.class})
    @ConditionalOnProperty(prefix = "common.auth", name = "store-type", havingValue = "redis")
    public TokenStore redisTokenStore(StringRedisTemplate stringRedisTemplate,
                                      RedisTemplate<String, Object> redisTemplate) {
        return new RedisTokenStore(stringRedisTemplate, redisTemplate);
    }

    @Bean
    @ConditionalOnBean({StringRedisTemplate.class, RedisTemplate.class})
    @ConditionalOnProperty(prefix = "common.auth", name = "store-type", havingValue = "hybrid")
    public TokenStore hybridTokenStore(StringRedisTemplate stringRedisTemplate,
                                       RedisTemplate<String, Object> redisTemplate) {
        return new HybridTokenStore(
                new RedisTokenStore(stringRedisTemplate, redisTemplate),
                new InMemoryTokenStore());
    }

    @Bean
    @ConditionalOnMissingBean
    public PermissionProvider emptyPermissionProvider() {
        return new EmptyPermissionProvider();
    }

    @Bean
    @ConditionalOnMissingBean
    public AuthTokenService authTokenService(TokenStore tokenStore,
                                             PermissionProvider permissionProvider,
                                             AuthProperties authProperties) {
        return new AuthTokenService(tokenStore, permissionProvider, authProperties);
    }

    @Bean
    @ConditionalOnMissingBean
    public AuthTokenAuthenticationFilter authTokenAuthenticationFilter(AuthTokenService authTokenService,
                                                                       AuthProperties authProperties) {
        return new AuthTokenAuthenticationFilter(authTokenService, authProperties);
    }

    @Bean
    @ConditionalOnMissingBean(WebSecurityConfigurerAdapter.class)
    public WebSecurityConfigurerAdapter scaffoldAuthWebSecurityConfigurer(AuthTokenAuthenticationFilter authTokenAuthenticationFilter,
                                                                          AuthProperties authProperties) {
        return new WebSecurityConfigurerAdapter() {
            @Override
            protected void configure(HttpSecurity http) throws Exception {
                http.csrf().disable()
                        .httpBasic().disable()
                        .formLogin().disable()
                        .sessionManagement().sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                        .and()
                        .exceptionHandling()
                        .authenticationEntryPoint((request, response, ex) -> writeAuthError(response, ErrorCodeEnum.UNAUTHORIZED))
                        .accessDeniedHandler((request, response, ex) -> writeAuthError(response, ErrorCodeEnum.FORBIDDEN));

                ExpressionUrlAuthorizationConfigurer<HttpSecurity>.ExpressionInterceptUrlRegistry registry =
                        http.authorizeRequests();
                if (authProperties.isEnableGlobalCheck()) {
                    String[] excludes = authProperties.getExcludePaths().toArray(new String[0]);
                    if (excludes.length > 0) {
                        registry.antMatchers(excludes).permitAll();
                    }
                    String[] includes = authProperties.getIncludePaths().toArray(new String[0]);
                    if (includes.length > 0) {
                        registry.antMatchers(includes).authenticated();
                    }
                    registry.anyRequest().permitAll();
                } else {
                    registry.anyRequest().permitAll();
                }

                http.addFilterBefore(authTokenAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);
            }
        };
    }

    @Bean
    @ConditionalOnMissingBean
    public AccessRateLimitProvider accessRateLimitProvider() {
        return new InMemoryAccessRateLimitProvider();
    }

    @Bean
    @ConditionalOnMissingBean
    public LoginFailLimitProvider loginFailLimitProvider() {
        return new InMemoryLoginFailLimitProvider();
    }

    @Bean
    @ConditionalOnMissingBean
    public LoginFailLimitService loginFailLimitService(LoginFailLimitProvider loginFailLimitProvider,
                                                       AuthProperties authProperties) {
        return new LoginFailLimitService(loginFailLimitProvider, authProperties);
    }

    @Bean
    @ConditionalOnMissingBean(name = "authWebMvcConfigurer")
    public WebMvcConfigurer authWebMvcConfigurer(AuthProperties authProperties,
                                                 AccessRateLimitProvider accessRateLimitProvider) {
        return new AuthWebMvcConfigurer(authProperties, accessRateLimitProvider);
    }

    private void writeAuthError(HttpServletResponse response, ErrorCodeEnum errorCodeEnum) throws IOException {
        response.setStatus(200);
        response.setCharacterEncoding(StandardCharsets.UTF_8.name());
        response.setContentType(MediaType.APPLICATION_JSON_UTF8_VALUE);
        BaseResponse body = BaseResponse.failed(errorCodeEnum.getCode(), errorCodeEnum.getMessage(), true);
        response.getWriter().write(objectMapper.writeValueAsString(body));
    }
}
