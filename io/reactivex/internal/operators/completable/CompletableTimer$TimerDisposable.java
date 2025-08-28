package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;

final class CompletableTimer.TimerDisposable extends AtomicReference implements b, Runnable {
    final d downstream;
    private static final long serialVersionUID = 0x2BF44FB13C34D015L;

    public CompletableTimer.TimerDisposable(d d0) {
        super();
        this.downstream = d0;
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
        this.downstream.onComplete();
    }

    public void setFuture(b b0) {
        DisposableHelper.replace(this, b0);
    }
}

