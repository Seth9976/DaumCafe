package com.google.common.util.concurrent;

import com.google.common.base.j0;

final class TrustedListenableFutureTask.TrustedFutureInterruptibleAsyncTask extends InterruptibleTask {
    private final A callable;

    public TrustedListenableFutureTask.TrustedFutureInterruptibleAsyncTask(I1 i10, A a0) {
        I1.this = i10;
        super();
        this.callable = (A)j0.checkNotNull(a0);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public void afterRanInterruptiblyFailure(Throwable throwable0) {
        I1.this.setException(throwable0);
    }

    public void afterRanInterruptiblySuccess(l1 l10) {
        I1.this.setFuture(l10);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public void afterRanInterruptiblySuccess(Object object0) {
        this.afterRanInterruptiblySuccess(((l1)object0));
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public final boolean isDone() {
        return I1.this.isDone();
    }

    public l1 runInterruptibly() {
        return (l1)j0.checkNotNull(this.callable.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.callable);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public Object runInterruptibly() {
        return this.runInterruptibly();
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public String toPendingString() {
        return this.callable.toString();
    }
}

