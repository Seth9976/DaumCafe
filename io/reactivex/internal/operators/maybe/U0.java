package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import v7.t;

public final class u0 implements b, t {
    public final t b;
    public final o c;
    public b d;

    public u0(t t0, o o0) {
        super();
        this.b = t0;
        this.c = o0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        b b0 = this.d;
        this.d = DisposableHelper.DISPOSED;
        b0.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override  // v7.t
    public void onComplete() {
        this.b.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        Object object1;
        t t0;
        try {
            t0 = this.b;
            object1 = N.requireNonNull(this.c.apply(object0), "The mapper returned a null item");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            t0.onError(throwable0);
            return;
        }
        t0.onSuccess(object1);
    }
}

