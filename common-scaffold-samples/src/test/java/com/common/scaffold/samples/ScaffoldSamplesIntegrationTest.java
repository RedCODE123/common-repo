package com.common.scaffold.samples;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = ScaffoldSamplesApplication.class,
        properties = {
                "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,org.mybatis.spring.boot.autoconfigure.MybatisAutoConfiguration",
                "common.auth.enable-global-check=false"
        }
)
@AutoConfigureMockMvc
public class ScaffoldSamplesIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    public void shouldReturnOkFromPing() throws Exception {
        mockMvc.perform(get("/samples/ping"))
                .andExpect(status().isOk())
                .andExpect(content().string("ok"));
    }
}
