package com.common.scaffold.starter.mybatis.config;

import com.common.scaffold.starter.mybatis.builder.QuerySqlBuilder;
import com.common.scaffold.starter.mybatis.parser.QueryCommandParser;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
@EnableConfigurationProperties(QueryProperties.class)
@ConditionalOnProperty(prefix = "common.mybatis.query", name = "enabled", havingValue = "true", matchIfMissing = true)
public class MybatisStarterAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public QueryCommandParser queryCommandParser(QueryProperties queryProperties) {
        return new QueryCommandParser(queryProperties);
    }

    @Bean
    @ConditionalOnMissingBean
    public QuerySqlBuilder querySqlBuilder() {
        return new QuerySqlBuilder();
    }
}
