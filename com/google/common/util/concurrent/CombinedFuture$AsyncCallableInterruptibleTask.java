package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.util.concurrent.Executor;

final class CombinedFuture.AsyncCallableInterruptibleTask extends CombinedFuture.CombinedFutureInterruptibleTask {
    private final A callable;

    public CombinedFuture.AsyncCallableInterruptibleTask(A0 a00, A a0, Executor executor0) {
        A0.this = a00;
        super(a00, executor0);
        this.callable = (A)j0.checkNotNull(a0);
    }

    public l1 runInterruptibly() {
        return (l1)j0.checkNotNull(this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public Object runInterruptibly() {
        return this.runInterruptibly();
    }

    public void setValue(l1 l10) {
        A0.this.setFuture(l10);
    }

    @Override  // com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask
    public void setValue(Object object0) {
        this.setValue(((l1)object0));
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public String toPendingString() {
        return this.callable.toString();
    }
}

