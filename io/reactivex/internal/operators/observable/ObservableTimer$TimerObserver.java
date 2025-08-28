package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableTimer.TimerObserver extends AtomicReference implements b, Runnable {
    final H downstream;
    private static final long serialVersionUID = 0xD902BD31A5E97959L;

    public ObservableTimer.TimerObserver(H h0) {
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
        if(!this.isDisposed()) {
            this.downstream.onNext(0L);
            this.lazySet(EmptyDisposable.INSTANCE);
            this.downstream.onComplete();
        }
    }

    public void setResource(b b0) {
        DisposableHelper.trySet(this, b0);
    }
}

