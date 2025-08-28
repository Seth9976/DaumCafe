package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class ObserverResourceWrapper extends AtomicReference implements b, H {
    final H downstream;
    private static final long serialVersionUID = -8612022020200669122L;
    final AtomicReference upstream;

    public ObserverResourceWrapper(H h0) {
        super();
        this.upstream = new AtomicReference();
        this.downstream = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.H
    public void onComplete() {
        this.dispose();
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.dispose();
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this.upstream, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    public void setResource(b b0) {
        DisposableHelper.set(this, b0);
    }
}

