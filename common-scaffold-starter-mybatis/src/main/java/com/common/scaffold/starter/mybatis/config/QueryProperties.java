package com.common.scaffold.starter.mybatis.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;

@ConfigurationProperties(prefix = "common.mybatis.query")
public class QueryProperties {

    private boolean enabled = true;
    private Set<String> allowedFields = new LinkedHashSet<>(Arrays.asList("id", "create_by", "update_by", "create_time", "update_time"));
    private Set<String> allowedOperators = new LinkedHashSet<>(Arrays.asList("eq", "ne", "like", "gt", "ge", "lt", "le", "in"));

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public Set<String> getAllowedFields() {
        return allowedFields;
    }

    public void setAllowedFields(Set<String> allowedFields) {
        this.allowedFields = allowedFields;
    }

    public Set<String> getAllowedOperators() {
        return allowedOperators;
    }

    public void setAllowedOperators(Set<String> allowedOperators) {
        this.allowedOperators = allowedOperators;
    }
}
