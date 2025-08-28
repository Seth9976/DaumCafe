package com.google.common.util.concurrent;

import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.RunnableFuture;

public abstract class s extends AbstractExecutorService implements o1 {
    public s() {
        super();
    }

    @Override
    public final RunnableFuture newTaskFor(Runnable runnable0, Object object0) {
        return new I1(Executors.callable(runnable0, object0));
    }

    @Override
    public final RunnableFuture newTaskFor(Callable callable0) {
        return new I1(callable0);
    }

    @Override  // com.google.common.util.concurrent.o1
    public l1 submit(Runnable runnable0) {
        return (l1)super.submit(runnable0);
    }

    @Override  // com.google.common.util.concurrent.o1
    public l1 submit(Runnable runnable0, Object object0) {
        return (l1)super.submit(runnable0, object0);
    }

    @Override  // com.google.common.util.concurrent.o1
    public l1 submit(Callable callable0) {
        return (l1)super.submit(callable0);
    }

    @Override  // com.google.common.util.concurrent.o1
    public Future submit(Runnable runnable0) {
        return this.submit(runnable0);
    }

    @Override  // com.google.common.util.concurrent.o1
    public Future submit(Runnable runnable0, Object object0) {
        return this.submit(runnable0, object0);
    }

    @Override  // com.google.common.util.concurrent.o1
    public Future submit(Callable callable0) {
        return this.submit(callable0);
    }
}

