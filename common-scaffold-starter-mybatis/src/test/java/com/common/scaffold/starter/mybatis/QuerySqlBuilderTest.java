package com.common.scaffold.starter.mybatis;

import com.common.scaffold.starter.mybatis.builder.QuerySqlBuilder;
import com.common.scaffold.starter.mybatis.model.QueryBuildResult;
import com.common.scaffold.starter.mybatis.model.QueryCommand;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import java.util.Arrays;
import java.util.Collections;

public class QuerySqlBuilderTest {

    private QuerySqlBuilder querySqlBuilder;

    @Before
    public void setUp() {
        querySqlBuilder = new QuerySqlBuilder();
    }

    @Test
    public void shouldReturnEmptyResultWhenNoCommands() {
        QueryBuildResult result = querySqlBuilder.build(Collections.<QueryCommand>emptyList());
        Assert.assertEquals("", result.getWhereSql());
        Assert.assertTrue(result.getParameters().isEmpty());
    }

    @Test
    public void shouldBuildWhereSqlAndParameters() {
        QueryCommand eq = new QueryCommand();
        eq.setField("id");
        eq.setOperator("eq");
        eq.setValue(1L);

        QueryCommand like = new QueryCommand();
        like.setField("create_by");
        like.setOperator("like");
        like.setValue("admin%");

        QueryBuildResult result = querySqlBuilder.build(Arrays.asList(eq, like));
        Assert.assertEquals(" where id = #{params[0]} and create_by like #{params[1]}", result.getWhereSql());
        Assert.assertEquals(2, result.getParameters().size());
        Assert.assertEquals(1L, result.getParameters().get(0));
        Assert.assertEquals("admin%", result.getParameters().get(1));
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldRejectUnsupportedOperator() {
        QueryCommand invalid = new QueryCommand();
        invalid.setField("id");
        invalid.setOperator("between");
        invalid.setValue("1,2");
        querySqlBuilder.build(Collections.singletonList(invalid));
    }
}
