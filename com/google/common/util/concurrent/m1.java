package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public final class m1 extends FutureTask implements l1 {
    public final H0 b;

    public m1(Runnable runnable0, Object object0) {
        super(runnable0, object0);
        this.b = new H0();
    }

    public m1(Callable callable0) {
        super(callable0);
        this.b = new H0();
    }

    @Override  // com.google.common.util.concurrent.l1
    public void addListener(Runnable runnable0, Executor executor0) {
        this.b.add(runnable0, executor0);
    }

    public static m1 create(Runnable runnable0, Object object0) {
        return new m1(runnable0, object0);
    }

    public static m1 create(Callable callable0) {
        return new m1(callable0);
    }

    @Override
    public final void done() {
        this.b.execute();
    }

    @Override
    public Object get(long v, TimeUnit timeUnit0) {
        long v1 = timeUnit0.toNanos(v);
        return v1 > 0x1DCD64FFFFFFFFFFL ? super.get(Math.min(v1, 0x1DCD64FFFFFFFFFFL), TimeUnit.NANOSECONDS) : super.get(v, timeUnit0);
    }
}

