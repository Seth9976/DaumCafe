package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class w1 extends t1 implements p1 {
    public final ScheduledExecutorService c;

    public w1(ScheduledExecutorService scheduledExecutorService0) {
        super(scheduledExecutorService0);
        this.c = (ScheduledExecutorService)j0.checkNotNull(scheduledExecutorService0);
    }

    @Override  // com.google.common.util.concurrent.p1
    public n1 schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        I1 i10 = new I1(Executors.callable(runnable0, null));
        return new u1(i10, this.c.schedule(i10, v, timeUnit0));
    }

    @Override  // com.google.common.util.concurrent.p1
    public n1 schedule(Callable callable0, long v, TimeUnit timeUnit0) {
        I1 i10 = new I1(callable0);
        return new u1(i10, this.c.schedule(i10, v, timeUnit0));
    }

    @Override  // com.google.common.util.concurrent.p1
    public ScheduledFuture schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        return this.schedule(runnable0, v, timeUnit0);
    }

    @Override  // com.google.common.util.concurrent.p1
    public ScheduledFuture schedule(Callable callable0, long v, TimeUnit timeUnit0) {
        return this.schedule(callable0, v, timeUnit0);
    }

    @Override  // com.google.common.util.concurrent.p1
    public n1 scheduleAtFixedRate(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        v1 v10 = new v1(runnable0);
        return new u1(v10, this.c.scheduleAtFixedRate(v10, v, v1, timeUnit0));
    }

    @Override  // com.google.common.util.concurrent.p1
    public ScheduledFuture scheduleAtFixedRate(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        return this.scheduleAtFixedRate(runnable0, v, v1, timeUnit0);
    }

    @Override  // com.google.common.util.concurrent.p1
    public n1 scheduleWithFixedDelay(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        v1 v10 = new v1(runnable0);
        return new u1(v10, this.c.scheduleWithFixedDelay(v10, v, v1, timeUnit0));
    }

    @Override  // com.google.common.util.concurrent.p1
    public ScheduledFuture scheduleWithFixedDelay(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        return this.scheduleWithFixedDelay(runnable0, v, v1, timeUnit0);
    }
}

