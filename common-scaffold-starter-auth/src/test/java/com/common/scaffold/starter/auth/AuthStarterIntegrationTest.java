package com.common.scaffold.starter.auth;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import javax.servlet.http.Cookie;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = AuthStarterTestApplication.class,
        properties = {
                "common.auth.enabled=true",
                "common.auth.enable-global-check=false",
                "common.auth.enable-access-rate-limit=true",
                "common.auth.enable-login-fail-limit=true",
                "common.auth.login-fail-max-count=2",
                "common.auth.login-fail-window-seconds=300",
                "common.auth.login-fail-lock-seconds=300",
                "common.auth.store-type=memory"
        })
@AutoConfigureMockMvc
public class AuthStarterIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void shouldRejectWhenNotLogin() throws Exception {
        mockMvc.perform(get("/auth/require-login"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("UNAUTHORIZED")));
    }

    @Test
    public void shouldAllowAfterLogin() throws Exception {
        Cookie loginCookie = mockMvc.perform(post("/auth/login/admin"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getCookie("common-token");

        mockMvc.perform(get("/auth/require-login").cookie(loginCookie))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"success\":true")));
    }

    @Test
    public void shouldCheckRoleAndPerm() throws Exception {
        Cookie userCookie = mockMvc.perform(post("/auth/login/user"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getCookie("common-token");

        mockMvc.perform(get("/auth/require-role").cookie(userCookie))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("FORBIDDEN")));

        mockMvc.perform(get("/auth/require-perm").cookie(userCookie))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("FORBIDDEN")));

        Cookie adminCookie = mockMvc.perform(post("/auth/login/admin"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getCookie("common-token");

        mockMvc.perform(get("/auth/require-role").cookie(adminCookie))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"success\":true")));

        mockMvc.perform(get("/auth/require-perm").cookie(adminCookie))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"success\":true")));
    }

    @Test
    public void shouldRateLimitWhenExceedThreshold() throws Exception {
        mockMvc.perform(get("/auth/rate-limit"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"success\":true")));

        mockMvc.perform(get("/auth/rate-limit"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("\"success\":true")));

        mockMvc.perform(get("/auth/rate-limit"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("TOO_MANY_REQUESTS")));
    }

    @Test
    public void shouldBlockLoginWhenFailExceedThreshold() throws Exception {
        mockMvc.perform(post("/auth/login/blocked-user"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("UNAUTHORIZED")));

        mockMvc.perform(post("/auth/login/blocked-user"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("UNAUTHORIZED")));

        mockMvc.perform(post("/auth/login/blocked-user"))
                .andExpect(status().isOk())
                .andExpect(content().string(org.hamcrest.Matchers.containsString("LOGIN_BLOCKED")));
    }

    @Test
    public void shouldInjectLoginContext() throws Exception {
        Cookie loginCookie = mockMvc.perform(post("/auth/login/admin"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getCookie("common-token");

        mockMvc.perform(get("/auth/ctx").cookie(loginCookie))
                .andExpect(status().isOk())
                .andExpect(content().string("admin"));
    }
}
