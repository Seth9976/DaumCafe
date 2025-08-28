package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import oe.c;
import oe.d;
import v7.H;

public final class c1 implements d, H {
    public final c b;
    public b c;

    public c1(c c0) {
        super();
        this.b = c0;
    }

    @Override  // oe.d
    public void cancel() {
        this.c.dispose();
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
        this.b.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.c = b0;
        this.b.onSubscribe(this);
    }

    @Override  // oe.d
    public void request(long v) {
    }
}

