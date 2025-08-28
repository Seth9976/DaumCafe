package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

final class SingleTimer.TimerDisposable extends AtomicReference implements b, Runnable {
    final Q downstream;
    private static final long serialVersionUID = 0x757B2623468F669AL;

    public SingleTimer.TimerDisposable(Q q0) {
        super();
        this.downstream = q0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override
    public void run() {
        this.downstream.onSuccess(0L);
    }

    public void setFuture(b b0) {
        DisposableHelper.replace(this, b0);
    }
}

