package com.google.firebase.concurrent;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;

public abstract class j {
    public static Executor directExecutor() {
        return FirebaseExecutors.DirectExecutor.INSTANCE;
    }

    public static Executor newLimitedConcurrencyExecutor(Executor executor0, int v) {
        return new k(executor0, v);
    }

    public static ExecutorService newLimitedConcurrencyExecutorService(ExecutorService executorService0, int v) {
        return new n(executorService0, v);
    }

    public static ScheduledExecutorService newLimitedConcurrencyScheduledExecutorService(ExecutorService executorService0, int v) {
        return new e(j.newLimitedConcurrencyExecutorService(executorService0, v), ((ScheduledExecutorService)ExecutorsRegistrar.d.get()));
    }

    public static o newPausableExecutor(Executor executor0) {
        return new p(executor0);
    }

    public static q newPausableExecutorService(ExecutorService executorService0) {
        return new r(executorService0);
    }

    public static s newPausableScheduledExecutorService(ScheduledExecutorService scheduledExecutorService0) {
        return new t(j.newPausableExecutorService(scheduledExecutorService0), ((ScheduledExecutorService)ExecutorsRegistrar.d.get()));
    }

    public static Executor newSequentialExecutor(Executor executor0) {
        return new w(executor0);
    }
}

