package com.common.scaffold.starter.dataperm.context;

public final class DataPermConditionHolder {

    private static final ThreadLocal<DataPermCondition> HOLDER = new ThreadLocal<>();

    private DataPermConditionHolder() {
    }

    public static void set(DataPermCondition condition) {
        HOLDER.set(condition);
    }

    public static DataPermCondition get() {
        return HOLDER.get();
    }

    public static void clear() {
        HOLDER.remove();
    }
}
