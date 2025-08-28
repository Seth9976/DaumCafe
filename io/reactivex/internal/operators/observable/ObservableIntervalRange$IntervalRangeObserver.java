package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableIntervalRange.IntervalRangeObserver extends AtomicReference implements b, Runnable {
    long count;
    final H downstream;
    final long end;
    private static final long serialVersionUID = 0x1A41427056E6124CL;

    public ObservableIntervalRange.IntervalRangeObserver(H h0, long v, long v1) {
        super();
        this.downstream = h0;
        this.count = v;
        this.end = v1;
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
        if(!this.isDisposed()) {
            long v = this.count;
            this.downstream.onNext(v);
            if(v == this.end) {
                DisposableHelper.dispose(this);
                this.downstream.onComplete();
                return;
            }
            this.count = v + 1L;
        }
    }

    public void setResource(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

