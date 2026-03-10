package com.common.scaffold.starter.dataperm;

import com.common.scaffold.starter.dataperm.context.DataPermConditionHolder;
import com.common.scaffold.starter.dataperm.provider.DataPermConditionResolver;
import org.junit.Assert;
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
        classes = {DataPermStarterTestApplication.class, DataPermTestController.class},
        properties = {
                "common.dataperm.enabled=true",
                "common.dataperm.deny-when-no-user=true",
                "spring.autoconfigure.exclude=org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration,org.mybatis.spring.boot.autoconfigure.MybatisAutoConfiguration"
        })
@AutoConfigureMockMvc
public class DataPermStarterIntegrationTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private DataPermConditionResolver dataPermConditionResolver;

    @Test
    public void shouldLoadResolverBean() {
        Assert.assertNotNull(dataPermConditionResolver);
    }

    @Test
    public void shouldUseMethodScopeOverClassScope() throws Exception {
        String result = mockMvc.perform(get("/dataperm/method-self").header("X-User-Id", "u100"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Assert.assertEquals("SELF|create_by|u100", result);
    }

    @Test
    public void shouldUseClassScopeWhenMethodHasNoAnnotation() throws Exception {
        String result = mockMvc.perform(get("/dataperm/class-all"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Assert.assertEquals("ALL", result);
    }

    @Test
    public void shouldKeepNoScopeAsNone() throws Exception {
        String result = mockMvc.perform(get("/dataperm/no-scope"))
                .andExpect(status().isOk())
                .andReturn()
                .getResponse()
                .getContentAsString();

        Assert.assertEquals("NONE", result);
    }

    @Test
    public void shouldClearContextAfterRequest() throws Exception {
        mockMvc.perform(get("/dataperm/class-all"))
                .andExpect(status().isOk());

        Assert.assertNull(DataPermConditionHolder.get());
    }
}
