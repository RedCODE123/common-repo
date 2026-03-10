package com.common.scaffold.starter.mybatis.parser;

import com.common.scaffold.starter.mybatis.config.QueryProperties;
import com.common.scaffold.starter.mybatis.model.QueryCommand;

public class QueryCommandParser {

    private final QueryProperties queryProperties;

    public QueryCommandParser(QueryProperties queryProperties) {
        this.queryProperties = queryProperties;
    }

    public QueryCommand parse(String field, String operator, Object value) {
        String safeField = normalize(field);
        String safeOperator = normalize(operator);
        validateField(safeField);
        validateOperator(safeOperator);
        QueryCommand command = new QueryCommand();
        command.setField(safeField);
        command.setOperator(safeOperator);
        command.setValue(value);
        return command;
    }

    private void validateField(String field) {
        if (!queryProperties.getAllowedFields().contains(field)) {
            throw new IllegalArgumentException("unsupported field: " + field);
        }
    }

    private void validateOperator(String operator) {
        if (!queryProperties.getAllowedOperators().contains(operator)) {
            throw new IllegalArgumentException("unsupported operator: " + operator);
        }
    }

    private String normalize(String input) {
        if (input == null) {
            return "";
        }
        return input.trim().toLowerCase();
    }
}
