package com.google.firebase.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public final class n extends k implements ExecutorService {
    public final ExecutorService e;

    public n(ExecutorService executorService0, int v) {
        super(executorService0, v);
        this.e = executorService0;
    }

    @Override
    public boolean awaitTermination(long v, TimeUnit timeUnit0) {
        return this.e.awaitTermination(v, timeUnit0);
    }

    @Override
    public List invokeAll(Collection collection0) {
        return this.e.invokeAll(collection0);
    }

    @Override
    public List invokeAll(Collection collection0, long v, TimeUnit timeUnit0) {
        return this.e.invokeAll(collection0, v, timeUnit0);
    }

    @Override
    public Object invokeAny(Collection collection0) {
        return this.e.invokeAny(collection0);
    }

    @Override
    public Object invokeAny(Collection collection0, long v, TimeUnit timeUnit0) {
        return this.e.invokeAny(collection0, v, timeUnit0);
    }

    @Override
    public boolean isShutdown() {
        return this.e.isShutdown();
    }

    @Override
    public boolean isTerminated() {
        return this.e.isTerminated();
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
        return this.submit(new l(runnable0, 0));
    }

    @Override
    public Future submit(Runnable runnable0, Object object0) {
        return this.submit(new m(runnable0, object0, 0));
    }

    @Override
    public Future submit(Callable callable0) {
        Future future0 = new FutureTask(callable0);
        this.execute(((Runnable)future0));
        return future0;
    }
}

