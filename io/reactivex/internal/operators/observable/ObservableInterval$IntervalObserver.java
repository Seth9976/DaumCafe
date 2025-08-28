package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableInterval.IntervalObserver extends AtomicReference implements b, Runnable {
    long count;
    final H downstream;
    private static final long serialVersionUID = 0x4CFFCF692D13B6FL;

    public ObservableInterval.IntervalObserver(H h0) {
        super();
        this.downstream = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override
    public void run() {
        if(this.get() != DisposableHelper.DISPOSED) {
            long v = this.count;
            this.count = v + 1L;
            this.downstream.onNext(v);
        }
    }

    public void setResource(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

