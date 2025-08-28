package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

abstract class CombinedFuture.CombinedFutureInterruptibleTask extends InterruptibleTask {
    private final Executor listenerExecutor;

    public CombinedFuture.CombinedFutureInterruptibleTask(A0 a00, Executor executor0) {
        A0.this = a00;
        super();
        this.listenerExecutor = (Executor)j0.checkNotNull(executor0);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public final void afterRanInterruptiblyFailure(Throwable throwable0) {
        A0 a00 = A0.this;
        a00.q = null;
        if(throwable0 instanceof ExecutionException) {
            a00.setException(((ExecutionException)throwable0).getCause());
            return;
        }
        if(throwable0 instanceof CancellationException) {
            a00.cancel(false);
            return;
        }
        a00.setException(throwable0);
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public final void afterRanInterruptiblySuccess(Object object0) {
        A0.this.q = null;
        this.setValue(object0);
    }

    public final void execute() {
        try {
            this.listenerExecutor.execute(this);
        }
        catch(RejectedExecutionException rejectedExecutionException0) {
            A0.this.setException(rejectedExecutionException0);
        }
    }

    @Override  // com.google.common.util.concurrent.InterruptibleTask
    public final boolean isDone() {
        return A0.this.isDone();
    }

    public abstract void setValue(Object arg1);
}

