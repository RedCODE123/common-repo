package com.common.scaffold.core.dataperm;

import java.lang.annotation.*;

@Target({ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface DataScope {
    DataScopeType type() default DataScopeType.SELF;

    String field() default "create_by";
}
