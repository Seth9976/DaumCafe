package com.google.common.util.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public interface p1 extends o1, ScheduledExecutorService {
    @Override  // com.google.common.util.concurrent.o1
    List invokeAll(Collection arg1);

    @Override  // com.google.common.util.concurrent.o1
    List invokeAll(Collection arg1, long arg2, TimeUnit arg3);

    n1 schedule(Runnable arg1, long arg2, TimeUnit arg3);

    n1 schedule(Callable arg1, long arg2, TimeUnit arg3);

    @Override
    default ScheduledFuture schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        return ((w1)this).schedule(runnable0, v, timeUnit0);
    }

    @Override
    default ScheduledFuture schedule(Callable callable0, long v, TimeUnit timeUnit0) {
        return ((w1)this).schedule(callable0, v, timeUnit0);
    }

    n1 scheduleAtFixedRate(Runnable arg1, long arg2, long arg3, TimeUnit arg4);

    @Override
    default ScheduledFuture scheduleAtFixedRate(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        return ((w1)this).scheduleAtFixedRate(runnable0, v, v1, timeUnit0);
    }

    n1 scheduleWithFixedDelay(Runnable arg1, long arg2, long arg3, TimeUnit arg4);

    @Override
    default ScheduledFuture scheduleWithFixedDelay(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        return ((w1)this).scheduleWithFixedDelay(runnable0, v, v1, timeUnit0);
    }

    @Override  // com.google.common.util.concurrent.o1
    l1 submit(Runnable arg1);

    @Override  // com.google.common.util.concurrent.o1
    l1 submit(Runnable arg1, Object arg2);

    @Override  // com.google.common.util.concurrent.o1
    l1 submit(Callable arg1);

    @Override  // com.google.common.util.concurrent.o1
    default Future submit(Runnable runnable0) {
        return o1.super.submit(runnable0);
    }

    @Override  // com.google.common.util.concurrent.o1
    default Future submit(Runnable runnable0, Object object0) {
        return o1.super.submit(runnable0, object0);
    }

    @Override  // com.google.common.util.concurrent.o1
    default Future submit(Callable callable0) {
        return o1.super.submit(callable0);
    }
}

