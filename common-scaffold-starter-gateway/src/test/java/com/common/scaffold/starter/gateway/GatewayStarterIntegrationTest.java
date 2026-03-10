package com.common.scaffold.starter.gateway;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = GatewayStarterTestApplication.class,
        properties = {
                "common.gateway.enabled=true",
                "common.gateway.auth-header=X-Auth-Token",
                "common.gateway.required-token=secret-token"
        }
)
@AutoConfigureMockMvc
public class GatewayStarterIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void shouldReturnUnauthorizedWhenTokenMissing() throws Exception {
        mockMvc.perform(get("/gateway/ping"))
                .andExpect(status().isUnauthorized());
    }

    @Test
    public void shouldAllowRequestWhenTokenMatches() throws Exception {
        mockMvc.perform(get("/gateway/ping").header("X-Auth-Token", "secret-token"))
                .andExpect(status().isOk());
    }
}
