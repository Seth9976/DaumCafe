package com.google.common.util.concurrent;

import com.bumptech.glide.h;
import com.google.common.base.j0;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

public abstract class x1 {
    public static Executor a(Executor executor0, M0 m00) {
        j0.checkNotNull(executor0);
        j0.checkNotNull(m00);
        return executor0 == x1.directExecutor() ? executor0 : new q1(executor0, m00);
    }

    public static void addDelayedShutdownHook(ExecutorService executorService0, long v, TimeUnit timeUnit0) {
        h.a(executorService0, v, timeUnit0);
    }

    public static Executor directExecutor() {
        return DirectExecutor.INSTANCE;
    }

    public static ExecutorService getExitingExecutorService(ThreadPoolExecutor threadPoolExecutor0) {
        TimeUnit timeUnit0 = TimeUnit.SECONDS;
        threadPoolExecutor0.setThreadFactory(new E1().setDaemon(true).setThreadFactory(threadPoolExecutor0.getThreadFactory()).build());
        ExecutorService executorService0 = Executors.unconfigurableExecutorService(threadPoolExecutor0);
        h.a(threadPoolExecutor0, 120L, timeUnit0);
        return executorService0;
    }

    public static ExecutorService getExitingExecutorService(ThreadPoolExecutor threadPoolExecutor0, long v, TimeUnit timeUnit0) {
        threadPoolExecutor0.setThreadFactory(new E1().setDaemon(true).setThreadFactory(threadPoolExecutor0.getThreadFactory()).build());
        ExecutorService executorService0 = Executors.unconfigurableExecutorService(threadPoolExecutor0);
        h.a(threadPoolExecutor0, v, timeUnit0);
        return executorService0;
    }

    public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0) {
        TimeUnit timeUnit0 = TimeUnit.SECONDS;
        scheduledThreadPoolExecutor0.setThreadFactory(new E1().setDaemon(true).setThreadFactory(scheduledThreadPoolExecutor0.getThreadFactory()).build());
        ScheduledExecutorService scheduledExecutorService0 = Executors.unconfigurableScheduledExecutorService(scheduledThreadPoolExecutor0);
        h.a(scheduledThreadPoolExecutor0, 120L, timeUnit0);
        return scheduledExecutorService0;
    }

    public static ScheduledExecutorService getExitingScheduledExecutorService(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor0, long v, TimeUnit timeUnit0) {
        scheduledThreadPoolExecutor0.setThreadFactory(new E1().setDaemon(true).setThreadFactory(scheduledThreadPoolExecutor0.getThreadFactory()).build());
        ScheduledExecutorService scheduledExecutorService0 = Executors.unconfigurableScheduledExecutorService(scheduledThreadPoolExecutor0);
        h.a(scheduledThreadPoolExecutor0, v, timeUnit0);
        return scheduledExecutorService0;
    }

    public static o1 listeningDecorator(ExecutorService executorService0) {
        if(executorService0 instanceof o1) {
            return (o1)executorService0;
        }
        return executorService0 instanceof ScheduledExecutorService ? new w1(((ScheduledExecutorService)executorService0)) : new t1(executorService0);
    }

    public static p1 listeningDecorator(ScheduledExecutorService scheduledExecutorService0) {
        return scheduledExecutorService0 instanceof p1 ? ((p1)scheduledExecutorService0) : new w1(scheduledExecutorService0);
    }

    public static o1 newDirectExecutorService() {
        return new s1();
    }

    public static Executor newSequentialExecutor(Executor executor0) {
        return new A1(executor0);
    }

    public static ThreadFactory platformThreadFactory() {
        if(System.getProperty("com.google.appengine.runtime.environment") != null) {
            try {
                Class.forName("com.google.appengine.api.utils.SystemProperty");
            }
            catch(ClassNotFoundException unused_ex) {
                return Executors.defaultThreadFactory();
            }
            try {
                if(Class.forName("com.google.apphosting.api.ApiProxy").getMethod("getCurrentEnvironment", null).invoke(null, null) != null) {
                    return (ThreadFactory)Class.forName("com.google.appengine.api.ThreadManager").getMethod("currentRequestThreadFactory", null).invoke(null, null);
                }
            }
            catch(ClassNotFoundException | InvocationTargetException | IllegalAccessException | NoSuchMethodException unused_ex) {
            }
            return Executors.defaultThreadFactory();
        }
        return Executors.defaultThreadFactory();
    }

    public static boolean shutdownAndAwaitTermination(ExecutorService executorService0, long v, TimeUnit timeUnit0) {
        long v1 = timeUnit0.toNanos(v);
        executorService0.shutdown();
        try {
            TimeUnit timeUnit1 = TimeUnit.NANOSECONDS;
            if(!executorService0.awaitTermination(v1 / 2L, timeUnit1)) {
                executorService0.shutdownNow();
                executorService0.awaitTermination(v1 / 2L, timeUnit1);
                return executorService0.isTerminated();
            }
        }
        catch(InterruptedException unused_ex) {
            Thread.currentThread().interrupt();
            executorService0.shutdownNow();
            return executorService0.isTerminated();
        }
        return executorService0.isTerminated();
    }
}

