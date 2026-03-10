package com.common.scaffold.starter.dataperm.provider;

import com.common.scaffold.core.context.LoginUserContext;
import com.common.scaffold.core.dataperm.DataScope;
import com.common.scaffold.starter.dataperm.context.DataPermCondition;

public interface DataPermConditionResolver {

    DataPermCondition resolve(DataScope dataScope, LoginUserContext loginUserContext);
}
