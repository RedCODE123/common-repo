package com.common.scaffold.starter.mybatis;

import com.common.scaffold.starter.mybatis.config.QueryProperties;
import com.common.scaffold.starter.mybatis.model.QueryCommand;
import com.common.scaffold.starter.mybatis.parser.QueryCommandParser;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.LinkedHashSet;

public class QueryCommandParserTest {

    private QueryCommandParser parser;

    @Before
    public void setUp() {
        QueryProperties queryProperties = new QueryProperties();
        queryProperties.setAllowedFields(new LinkedHashSet<String>(Arrays.asList("id", "create_time")));
        queryProperties.setAllowedOperators(new LinkedHashSet<String>(Arrays.asList("eq", "like", "in")));
        parser = new QueryCommandParser(queryProperties);
    }

    @Test
    public void shouldParseValidCommand() {
        QueryCommand queryCommand = parser.parse(" id ", " EQ ", "100");
        Assert.assertEquals("id", queryCommand.getField());
        Assert.assertEquals("eq", queryCommand.getOperator());
        Assert.assertEquals("100", queryCommand.getValue());
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectUnsupportedField() {
        parser.parse("name", "eq", "a");
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectUnsupportedOperator() {
        parser.parse("id", "gt", "10");
    }
}
