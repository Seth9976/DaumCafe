package io.reactivex.internal.operators.observable;

import A7.c;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import v7.H;
import v7.t;

public final class o2 implements b, H {
    public final t b;
    public final c c;
    public boolean d;
    public Object e;
    public b f;

    public o2(t t0, c c0) {
        super();
        this.b = t0;
        this.c = c0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.f.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        Object object0 = this.e;
        this.e = null;
        t t0 = this.b;
        if(object0 != null) {
            t0.onSuccess(object0);
            return;
        }
        t0.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.e = null;
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(!this.d) {
            try {
                Object object1 = this.e;
                if(object1 == null) {
                    this.e = object0;
                    return;
                }
                this.e = N.requireNonNull(this.c.apply(object1, object0), "The reducer returned a null value");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.f.dispose();
                this.onError(throwable0);
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.f, b0)) {
            this.f = b0;
            this.b.onSubscribe(this);
        }
    }
}

