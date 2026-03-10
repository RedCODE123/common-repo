package com.common.scaffold.starter.threadpool.executor;

import org.springframework.core.task.TaskExecutor;

public class DefaultTaskExecutorProvider implements TaskExecutorProvider {

    private final TaskExecutor taskExecutor;

    public DefaultTaskExecutorProvider(TaskExecutor taskExecutor) {
        this.taskExecutor = taskExecutor;
    }

    @Override
    public TaskExecutor taskExecutor() {
        return taskExecutor;
    }
}
