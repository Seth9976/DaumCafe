package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import v7.H;

public final class p0 implements H {
    public final SequentialDisposable b;
    public final H c;
    public boolean d;
    public final q0 e;

    public p0(q0 q00, SequentialDisposable sequentialDisposable0, H h0) {
        super();
        this.e = q00;
        this.b = sequentialDisposable0;
        this.c = h0;
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        o0 o00 = new o0(this);
        this.e.b.subscribe(o00);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.c.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.onComplete();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.b.update(b0);
    }
}

