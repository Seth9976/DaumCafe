package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;
import v7.d;

final class CompletableAndThenObservable.AndThenObservableObserver extends AtomicReference implements b, H, d {
    final H downstream;
    F other;
    private static final long serialVersionUID = 0x83D160F5B9057B50L;

    public CompletableAndThenObservable.AndThenObservableObserver(H h0, F f0) {
        super();
        this.other = f0;
        this.downstream = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H, v7.d
    public void onComplete() {
        F f0 = this.other;
        if(f0 == null) {
            this.downstream.onComplete();
            return;
        }
        this.other = null;
        f0.subscribe(this);
    }

    @Override  // v7.H, v7.d
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H, v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.replace(this, b0);
    }
}

