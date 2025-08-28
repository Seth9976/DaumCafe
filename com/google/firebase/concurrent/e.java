package com.google.firebase.concurrent;

import I5.b;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public class e implements ScheduledExecutorService {
    public final ExecutorService b;
    public final ScheduledExecutorService c;

    public e(ExecutorService executorService0, ScheduledExecutorService scheduledExecutorService0) {
        super();
        this.b = executorService0;
        this.c = scheduledExecutorService0;
    }

    @Override
    public boolean awaitTermination(long v, TimeUnit timeUnit0) {
        return this.b.awaitTermination(v, timeUnit0);
    }

    @Override
    public void execute(Runnable runnable0) {
        this.b.execute(runnable0);
    }

    @Override
    public List invokeAll(Collection collection0) {
        return this.b.invokeAll(collection0);
    }

    @Override
    public List invokeAll(Collection collection0, long v, TimeUnit timeUnit0) {
        return this.b.invokeAll(collection0, v, timeUnit0);
    }

    @Override
    public Object invokeAny(Collection collection0) {
        return this.b.invokeAny(collection0);
    }

    @Override
    public Object invokeAny(Collection collection0, long v, TimeUnit timeUnit0) {
        return this.b.invokeAny(collection0, v, timeUnit0);
    }

    @Override
    public boolean isShutdown() {
        return this.b.isShutdown();
    }

    @Override
    public boolean isTerminated() {
        return this.b.isTerminated();
    }

    @Override
    public ScheduledFuture schedule(Runnable runnable0, long v, TimeUnit timeUnit0) {
        return new i(new b(this, runnable0, v, timeUnit0, 1));
    }

    @Override
    public ScheduledFuture schedule(Callable callable0, long v, TimeUnit timeUnit0) {
        return new i(new b(this, callable0, v, timeUnit0, 2));
    }

    @Override
    public ScheduledFuture scheduleAtFixedRate(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        return new i(new c(this, runnable0, v, v1, timeUnit0, 0));
    }

    @Override
    public ScheduledFuture scheduleWithFixedDelay(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        return new i(new c(this, runnable0, v, v1, timeUnit0, 1));
    }

    @Override
    public void shutdown() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override
    public List shutdownNow() {
        throw new UnsupportedOperationException("Shutting down is not allowed.");
    }

    @Override
    public Future submit(Runnable runnable0) {
        return this.b.submit(runnable0);
    }

    @Override
    public Future submit(Runnable runnable0, Object object0) {
        return this.b.submit(runnable0, object0);
    }

    @Override
    public Future submit(Callable callable0) {
        return this.b.submit(callable0);
    }
}

