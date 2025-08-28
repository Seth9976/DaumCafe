package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import v7.H;
import v7.d;

public final class x implements H {
    public final d b;

    public x(d d0) {
        super();
        this.b = d0;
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
        this.b.onSubscribe(b0);
    }
}

