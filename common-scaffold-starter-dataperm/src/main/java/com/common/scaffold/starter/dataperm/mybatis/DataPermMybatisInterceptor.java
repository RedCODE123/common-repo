package com.common.scaffold.starter.dataperm.mybatis;

import com.common.scaffold.core.dataperm.DataScopeType;
import com.common.scaffold.starter.dataperm.context.DataPermCondition;
import com.common.scaffold.starter.dataperm.context.DataPermConditionHolder;
import org.apache.commons.lang3.StringUtils;
import org.apache.ibatis.executor.statement.StatementHandler;
import org.apache.ibatis.mapping.BoundSql;
import org.apache.ibatis.mapping.SqlCommandType;
import org.apache.ibatis.plugin.Interceptor;
import org.apache.ibatis.plugin.Intercepts;
import org.apache.ibatis.plugin.Invocation;
import org.apache.ibatis.plugin.Plugin;
import org.apache.ibatis.plugin.Signature;
import org.apache.ibatis.reflection.MetaObject;
import org.apache.ibatis.reflection.SystemMetaObject;

import java.sql.Connection;
import java.util.Properties;

@Intercepts({@Signature(type = StatementHandler.class, method = "prepare", args = {Connection.class, Integer.class})})
public class DataPermMybatisInterceptor implements Interceptor {

    @Override
    public Object intercept(Invocation invocation) throws Throwable {
        StatementHandler statementHandler = (StatementHandler) invocation.getTarget();
        MetaObject metaObject = SystemMetaObject.forObject(statementHandler);
        SqlCommandType sqlCommandType = (SqlCommandType) metaObject.getValue("delegate.mappedStatement.sqlCommandType");
        if (sqlCommandType != SqlCommandType.SELECT) {
            return invocation.proceed();
        }
        DataPermCondition condition = DataPermConditionHolder.get();
        if (condition == null || condition.getType() == null || condition.getType() == DataScopeType.ALL) {
            return invocation.proceed();
        }
        if (condition.getType() != DataScopeType.SELF) {
            return invocation.proceed();
        }
        if (StringUtils.isBlank(condition.getField()) || StringUtils.isBlank(condition.getUserId())) {
            return invocation.proceed();
        }
        BoundSql boundSql = statementHandler.getBoundSql();
        String originalSql = boundSql.getSql();
        if (StringUtils.isBlank(originalSql)) {
            return invocation.proceed();
        }
        String lowerSql = originalSql.toLowerCase();
        String appendCondition = condition.getField() + " = '" + escapeSqlLiteral(condition.getUserId()) + "'";
        String newSql;
        if (lowerSql.contains(" where ")) {
            newSql = originalSql + " and " + appendCondition;
        } else {
            newSql = originalSql + " where " + appendCondition;
        }
        metaObject.setValue("delegate.boundSql.sql", newSql);
        return invocation.proceed();
    }

    @Override
    public Object plugin(Object target) {
        return Plugin.wrap(target, this);
    }

    @Override
    public void setProperties(Properties properties) {
    }

    private String escapeSqlLiteral(String value) {
        return value.replace("'", "''");
    }
}
