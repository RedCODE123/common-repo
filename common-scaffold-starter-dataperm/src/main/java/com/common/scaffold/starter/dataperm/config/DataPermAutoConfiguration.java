package com.common.scaffold.starter.dataperm.config;

import com.common.scaffold.starter.dataperm.interceptor.DataPermPrepareInterceptor;
import com.common.scaffold.starter.dataperm.mybatis.DataPermMybatisInterceptor;
import com.common.scaffold.starter.dataperm.provider.DataPermConditionResolver;
import com.common.scaffold.starter.dataperm.provider.DefaultDataPermConditionResolver;
import org.apache.ibatis.session.SqlSessionFactory;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.boot.autoconfigure.condition.ConditionalOnClass;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

import java.util.List;

@Configuration
@EnableConfigurationProperties(DataPermProperties.class)
@ConditionalOnProperty(prefix = "common.dataperm", name = "enabled", havingValue = "true", matchIfMissing = true)
public class DataPermAutoConfiguration {

    @Bean
    @ConditionalOnMissingBean
    public DataPermConditionResolver dataPermConditionResolver(DataPermProperties dataPermProperties) {
        return new DefaultDataPermConditionResolver(dataPermProperties);
    }

    @Bean
    @ConditionalOnMissingBean
    public DataPermPrepareInterceptor dataPermPrepareInterceptor(DataPermConditionResolver dataPermConditionResolver) {
        return new DataPermPrepareInterceptor(dataPermConditionResolver);
    }

    @Bean
    @ConditionalOnMissingBean(name = "dataPermWebMvcConfigurer")
    public WebMvcConfigurer dataPermWebMvcConfigurer(final DataPermPrepareInterceptor interceptor) {
        return new WebMvcConfigurer() {
            @Override
            public void addInterceptors(InterceptorRegistry registry) {
                registry.addInterceptor(interceptor).addPathPatterns("/**");
            }
        };
    }

    @Bean
    @ConditionalOnMissingBean
    public DataPermMybatisInterceptor dataPermMybatisInterceptor() {
        return new DataPermMybatisInterceptor();
    }

    @Bean
    @ConditionalOnClass(SqlSessionFactory.class)
    @ConditionalOnMissingBean(name = "dataPermMybatisInterceptorConfigurer")
    public Object dataPermMybatisInterceptorConfigurer(ObjectProvider<List<SqlSessionFactory>> sqlSessionFactoriesProvider,
                                                       DataPermMybatisInterceptor interceptor) {
        List<SqlSessionFactory> sqlSessionFactories = sqlSessionFactoriesProvider.getIfAvailable();
        if (sqlSessionFactories != null) {
            for (SqlSessionFactory sqlSessionFactory : sqlSessionFactories) {
                if (sqlSessionFactory != null) {
                    sqlSessionFactory.getConfiguration().addInterceptor(interceptor);
                }
            }
        }
        return new Object();
    }
}
