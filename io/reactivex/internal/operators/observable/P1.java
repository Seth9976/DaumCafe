package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import v7.H;
import v7.d;

public final class p1 implements b, H {
    public final d b;
    public b c;

    public p1(d d0) {
        super();
        this.b = d0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.c.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.c = b0;
        this.b.onSubscribe(this);
    }
}

