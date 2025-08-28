package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import v7.H;

public final class o0 implements H {
    public final p0 b;

    public o0(p0 p00) {
        super();
        this.b = p00;
    }

    @Override  // v7.H
    public void onComplete() {
        this.b.c.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.b.c.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.b.c.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.b.b.update(b0);
    }
}

