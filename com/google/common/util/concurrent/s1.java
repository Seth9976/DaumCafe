package com.google.common.util.concurrent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

public final class s1 extends s {
    public final Object b;
    public int c;
    public boolean d;

    public s1() {
        super();
        this.b = new Object();
        this.c = 0;
        this.d = false;
    }

    public final void a() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            int v = this.c - 1;
            this.c = v;
            if(v == 0) {
                this.b.notifyAll();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override
    public boolean awaitTermination(long v, TimeUnit timeUnit0) {
        long v1 = timeUnit0.toNanos(v);
        Object object0 = this.b;
        __monitor_enter(object0);
        while(!this.d || this.c != 0) {
            if(v1 > 0L) {
                try {
                    TimeUnit.NANOSECONDS.timedWait(this.b, v1);
                }
                catch(Throwable throwable0) {
                    __monitor_exit(object0);
                    throw throwable0;
                }
                continue;
            }
            __monitor_exit(object0);
            return false;
        }
        __monitor_exit(object0);
        return true;
    }

    @Override
    public void execute(Runnable runnable0) {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            if(this.d) {
                throw new RejectedExecutionException("Executor already shutdown");
            }
            ++this.c;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        try {
            runnable0.run();
        }
        catch(Throwable throwable1) {
            this.a();
            throw throwable1;
        }
        this.a();
    }

    @Override
    public boolean isShutdown() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.d;
    }

    @Override
    public boolean isTerminated() {
        __monitor_enter(this.b);
        __monitor_exit(this.b);
        return this.d && this.c == 0;
    }

    @Override
    public void shutdown() {
        Object object0 = this.b;
        __monitor_enter(object0);
        try {
            this.d = true;
            if(this.c == 0) {
                this.b.notifyAll();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    @Override
    public List shutdownNow() {
        this.shutdown();
        return Collections.emptyList();
    }
}

