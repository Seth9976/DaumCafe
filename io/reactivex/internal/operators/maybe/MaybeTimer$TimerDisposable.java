package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeTimer.TimerDisposable extends AtomicReference implements b, Runnable {
    final t downstream;
    private static final long serialVersionUID = 2875964065294031672L;

    public MaybeTimer.TimerDisposable(t t0) {
        super();
        this.downstream = t0;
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

