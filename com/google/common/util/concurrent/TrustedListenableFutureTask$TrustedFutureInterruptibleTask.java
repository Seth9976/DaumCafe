package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.util.concurrent.Callable;

final class TrustedListenableFutureTask.TrustedFutureInterruptibleTask extends InterruptibleTask {
    private final Callable callable;

    public TrustedListenableFutureTask.TrustedFutureInterruptibleTask(I1 i10, Callable callable0) {
        I1.this = i10;
        super();
        this.callable = (Callable)j0.checkNotNull(callable0);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public void afterRanInterruptiblyFailure(Throwable throwable0) {
        I1.this.setException(throwable0);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public void afterRanInterruptiblySuccess(Object object0) {
        I1.this.set(object0);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public final boolean isDone() {
        return I1.this.isDone();
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public Object runInterruptibly() {
        return this.callable.call();
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public String toPendingString() {
        return this.callable.toString();
    }
}

