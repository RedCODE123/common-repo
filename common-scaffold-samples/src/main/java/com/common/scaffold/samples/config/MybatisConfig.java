package com.common.scaffold.samples.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

/**
 * MyBatis 配置
 */
@Configuration
@MapperScan("com.common.scaffold.samples.mapper")
public class MybatisConfig {
}
