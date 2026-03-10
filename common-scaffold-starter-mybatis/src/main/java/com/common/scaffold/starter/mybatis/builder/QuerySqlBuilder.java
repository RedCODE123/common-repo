package com.common.scaffold.starter.mybatis.builder;

import com.common.scaffold.starter.mybatis.model.QueryBuildResult;
import com.common.scaffold.starter.mybatis.model.QueryCommand;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QuerySqlBuilder {

    public QueryBuildResult build(List<QueryCommand> commands) {
        if (commands == null || commands.isEmpty()) {
            QueryBuildResult empty = new QueryBuildResult();
            empty.setWhereSql("");
            empty.setParameters(Collections.emptyList());
            return empty;
        }
        List<String> conditions = new ArrayList<>();
        List<Object> parameters = new ArrayList<>();
        int index = 0;
        for (QueryCommand command : commands) {
            String placeholder = "#{params[" + index + "]}";
            String operator = command.getOperator();
            if ("eq".equals(operator)) {
                conditions.add(command.getField() + " = " + placeholder);
                parameters.add(command.getValue());
            } else if ("ne".equals(operator)) {
                conditions.add(command.getField() + " != " + placeholder);
                parameters.add(command.getValue());
            } else if ("like".equals(operator)) {
                conditions.add(command.getField() + " like " + placeholder);
                parameters.add(command.getValue());
            } else if ("gt".equals(operator)) {
                conditions.add(command.getField() + " > " + placeholder);
                parameters.add(command.getValue());
            } else if ("ge".equals(operator)) {
                conditions.add(command.getField() + " >= " + placeholder);
                parameters.add(command.getValue());
            } else if ("lt".equals(operator)) {
                conditions.add(command.getField() + " < " + placeholder);
                parameters.add(command.getValue());
            } else if ("le".equals(operator)) {
                conditions.add(command.getField() + " <= " + placeholder);
                parameters.add(command.getValue());
            } else if ("in".equals(operator)) {
                conditions.add(command.getField() + " in (" + placeholder + ")");
                parameters.add(command.getValue());
            } else {
                throw new IllegalArgumentException("unsupported operator: " + operator);
            }
            index++;
        }
        QueryBuildResult result = new QueryBuildResult();
        result.setWhereSql(" where " + String.join(" and ", conditions));
        result.setParameters(parameters);
        return result;
    }
}
