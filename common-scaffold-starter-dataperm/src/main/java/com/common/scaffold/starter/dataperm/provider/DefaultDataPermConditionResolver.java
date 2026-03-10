package com.common.scaffold.starter.dataperm.provider;

import com.common.scaffold.core.context.LoginUserContext;
import com.common.scaffold.core.dataperm.DataScope;
import com.common.scaffold.core.dataperm.DataScopeType;
import com.common.scaffold.starter.dataperm.config.DataPermProperties;
import com.common.scaffold.starter.dataperm.context.DataPermCondition;

public class DefaultDataPermConditionResolver implements DataPermConditionResolver {

    private final DataPermProperties dataPermProperties;

    public DefaultDataPermConditionResolver(DataPermProperties dataPermProperties) {
        this.dataPermProperties = dataPermProperties;
    }

    @Override
    public DataPermCondition resolve(DataScope dataScope, LoginUserContext loginUserContext) {
        if (dataScope == null) {
            return null;
        }
        DataPermCondition condition = new DataPermCondition();
        condition.setType(dataScope.type());
        condition.setField(dataScope.field());
        if (dataScope.type() == DataScopeType.SELF) {
            String userId = loginUserContext == null ? null : loginUserContext.getUserId();
            if (userId == null && dataPermProperties.isDenyWhenNoUser()) {
                userId = "__NO_USER__";
            }
            condition.setUserId(userId);
        }
        return condition;
    }
}
