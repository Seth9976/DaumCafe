package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.H;
import v7.t;

public final class X2 implements b, H {
    public final t b;
    public b c;
    public Object d;
    public boolean e;

    public X2(t t0) {
        super();
        this.b = t0;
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
        if(this.e) {
            return;
        }
        this.e = true;
        Object object0 = this.d;
        this.d = null;
        t t0 = this.b;
        if(object0 == null) {
            t0.onComplete();
            return;
        }
        t0.onSuccess(object0);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.e) {
            a.onError(throwable0);
            return;
        }
        this.e = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.e) {
            return;
        }
        if(this.d != null) {
            this.e = true;
            this.c.dispose();
            IllegalArgumentException illegalArgumentException0 = new IllegalArgumentException("Sequence contains more than one element!");
            this.b.onError(illegalArgumentException0);
            return;
        }
        this.d = object0;
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }
}

