package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import v7.Q;
import v7.t;
import v7.y;

public final class p implements b, Q {
    public final t b;
    public final o c;
    public b d;

    public p(t t0, o o0) {
        super();
        this.b = t0;
        this.c = o0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        y y0;
        t t0;
        try {
            t0 = this.b;
            y0 = (y)N.requireNonNull(this.c.apply(object0), "The selector returned a null Notification");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            t0.onError(throwable0);
            return;
        }
        if(y0.isOnNext()) {
            t0.onSuccess(y0.getValue());
            return;
        }
        if(y0.isOnComplete()) {
            t0.onComplete();
            return;
        }
        t0.onError(y0.getError());
    }
}

