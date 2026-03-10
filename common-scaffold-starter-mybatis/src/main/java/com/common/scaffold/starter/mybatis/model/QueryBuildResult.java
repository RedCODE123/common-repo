package com.common.scaffold.starter.mybatis.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class QueryBuildResult {

    private String whereSql;
    private List<Object> parameters = new ArrayList<>();

    public String getWhereSql() {
        return whereSql;
    }

    public void setWhereSql(String whereSql) {
        this.whereSql = whereSql;
    }

    public List<Object> getParameters() {
        return Collections.unmodifiableList(parameters);
    }

    public void setParameters(List<Object> parameters) {
        this.parameters = parameters == null ? new ArrayList<Object>() : new ArrayList<Object>(parameters);
    }
}
