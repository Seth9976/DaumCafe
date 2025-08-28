package com.google.firebase.concurrent;

import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;

public final class r implements q {
    public final ExecutorService b;
    public final p c;

    public r(ExecutorService executorService0) {
        super();
        this.b = executorService0;
        this.c = new p(executorService0);
    }

    @Override
    public boolean awaitTermination(long v, TimeUnit timeUnit0) {
        return this.b.awaitTermination(v, timeUnit0);
    }

    @Override
    public void execute(Runnable runnable0) {
        this.c.execute(runnable0);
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

    @Override  // com.google.firebase.concurrent.q
    public boolean isPaused() {
        return this.c.isPaused();
    }

    @Override
    public boolean isShutdown() {
        return this.b.isShutdown();
    }

    @Override
    public boolean isTerminated() {
        return this.b.isTerminated();
    }

    @Override  // com.google.firebase.concurrent.q
    public void pause() {
        this.c.pause();
    }

    @Override  // com.google.firebase.concurrent.q
    public void resume() {
        this.c.resume();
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
        return this.submit(new l(runnable0, 1));
    }

    @Override
    public Future submit(Runnable runnable0, Object object0) {
        return this.submit(new m(runnable0, object0, 1));
    }

    @Override
    public Future submit(Callable callable0) {
        Future future0 = new FutureTask(callable0);
        this.execute(((Runnable)future0));
        return future0;
    }
}

