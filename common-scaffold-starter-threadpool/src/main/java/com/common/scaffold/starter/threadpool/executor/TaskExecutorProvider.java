package com.common.scaffold.starter.threadpool.executor;

import org.springframework.core.task.TaskExecutor;

public interface TaskExecutorProvider {

    TaskExecutor taskExecutor();
}
