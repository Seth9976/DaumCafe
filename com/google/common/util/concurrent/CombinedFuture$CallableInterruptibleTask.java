package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;

final class CombinedFuture.CallableInterruptibleTask extends CombinedFuture.CombinedFutureInterruptibleTask {
    private final Callable callable;

    public CombinedFuture.CallableInterruptibleTask(A0 a00, Callable callable0, Executor executor0) {
        A0.this = a00;
        super(a00, executor0);
        this.callable = (Callable)j0.checkNotNull(callable0);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public Object runInterruptibly() {
        return this.callable.call();
    }

    @Override  // com.google.common.util.concurrent.CombinedFuture$CombinedFutureInterruptibleTask
    public void setValue(Object object0) {
        A0.this.set(object0);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public String toPendingString() {
        return this.callable.toString();
    }
}

