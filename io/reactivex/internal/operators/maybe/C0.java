package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.d;
import v7.t;

public final class c0 implements b, d {
    public final t b;
    public b c;

    public c0(t t0) {
        super();
        this.b = t0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.c.dispose();
        this.c = DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // v7.d
    public void onComplete() {
        this.c = DisposableHelper.DISPOSED;
        this.b.onComplete();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.c = DisposableHelper.DISPOSED;
        this.b.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }
}

