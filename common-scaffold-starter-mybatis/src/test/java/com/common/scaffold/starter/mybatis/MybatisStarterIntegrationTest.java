package com.common.scaffold.starter.mybatis;

import com.common.scaffold.starter.mybatis.builder.QuerySqlBuilder;
import com.common.scaffold.starter.mybatis.config.QueryProperties;
import com.common.scaffold.starter.mybatis.parser.QueryCommandParser;
import org.junit.Assert;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(
        classes = MybatisStarterTestApplication.class,
        properties = {
                "common.mybatis.query.enabled=true",
                "common.mybatis.query.allowed-fields=id,create_time",
                "common.mybatis.query.allowed-operators=eq,gt"
        }
)
public class MybatisStarterIntegrationTest {

    @Autowired
    private QueryCommandParser queryCommandParser;

    @Autowired
    private QuerySqlBuilder querySqlBuilder;

    @Autowired
    private QueryProperties queryProperties;

    @Test
    public void shouldLoadStarterBeans() {
        Assert.assertNotNull(queryCommandParser);
        Assert.assertNotNull(querySqlBuilder);
        Assert.assertNotNull(queryProperties);
        Assert.assertTrue(queryProperties.getAllowedFields().contains("id"));
        Assert.assertTrue(queryProperties.getAllowedOperators().contains("eq"));
    }

    @Test
    public void shouldParseConfiguredCommand() {
        Assert.assertEquals("id", queryCommandParser.parse("id", "eq", "1").getField());
    }
}
