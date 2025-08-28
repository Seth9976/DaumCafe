package io.reactivex.internal.operators.observable;

import A7.c;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import v7.H;
import v7.Q;

public final class q2 implements b, H {
    public final Q b;
    public final c c;
    public Object d;
    public b e;

    public q2(Q q0, c c0, Object object0) {
        super();
        this.b = q0;
        this.d = object0;
        this.c = c0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.e.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        Object object0 = this.d;
        if(object0 != null) {
            this.d = null;
            this.b.onSuccess(object0);
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.d != null) {
            this.d = null;
            this.b.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        Object object1 = this.d;
        if(object1 != null) {
            try {
                this.d = N.requireNonNull(this.c.apply(object1, object0), "The reducer returned a null value");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.e.dispose();
                this.onError(throwable0);
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.e, b0)) {
            this.e = b0;
            this.b.onSubscribe(this);
        }
    }
}

