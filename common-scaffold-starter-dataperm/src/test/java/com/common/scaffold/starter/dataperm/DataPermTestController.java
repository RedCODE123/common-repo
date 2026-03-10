package com.common.scaffold.starter.dataperm;

import com.common.scaffold.core.dataperm.DataScope;
import com.common.scaffold.starter.dataperm.context.DataPermCondition;
import com.common.scaffold.starter.dataperm.context.DataPermConditionHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/dataperm")
public class DataPermTestController {

    @DataScope(type = com.common.scaffold.core.dataperm.DataScopeType.ALL)
    @GetMapping("/class-all")
    public String classAll() {
        DataPermCondition condition = DataPermConditionHolder.get();
        return condition == null || condition.getType() == null ? "NONE" : condition.getType().name();
    }

    @DataScope(type = com.common.scaffold.core.dataperm.DataScopeType.SELF, field = "create_by")
    @GetMapping("/method-self")
    public String methodSelf() {
        DataPermCondition condition = DataPermConditionHolder.get();
        if (condition == null) {
            return "NONE";
        }
        return condition.getType().name() + "|" + condition.getField() + "|" + condition.getUserId();
    }

    @GetMapping("/no-scope")
    public String noScope() {
        DataPermCondition condition = DataPermConditionHolder.get();
        return condition == null ? "NONE" : "HAS";
    }
}
