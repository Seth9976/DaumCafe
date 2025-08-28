package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.t;

public final class u implements b, t {
    public t b;
    public b c;

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.b = null;
        this.c.dispose();
        this.c = DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // v7.t
    public void onComplete() {
        this.c = DisposableHelper.DISPOSED;
        t t0 = this.b;
        if(t0 != null) {
            this.b = null;
            t0.onComplete();
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.c = DisposableHelper.DISPOSED;
        t t0 = this.b;
        if(t0 != null) {
            this.b = null;
            t0.onError(throwable0);
        }
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.c = DisposableHelper.DISPOSED;
        t t0 = this.b;
        if(t0 != null) {
            this.b = null;
            t0.onSuccess(object0);
        }
    }
}

