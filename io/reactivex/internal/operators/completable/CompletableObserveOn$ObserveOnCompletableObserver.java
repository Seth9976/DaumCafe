package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.M;
import v7.d;

final class CompletableObserveOn.ObserveOnCompletableObserver extends AtomicReference implements b, Runnable, d {
    final d downstream;
    Throwable error;
    final M scheduler;
    private static final long serialVersionUID = 0x76F356C87EBDA749L;

    public CompletableObserveOn.ObserveOnCompletableObserver(d d0, M m0) {
        super();
        this.downstream = d0;
        this.scheduler = m0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.d
    public void onComplete() {
        DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override
    public void run() {
        Throwable throwable0 = this.error;
        if(throwable0 != null) {
            this.error = null;
            this.downstream.onError(throwable0);
            return;
        }
        this.downstream.onComplete();
    }
}

