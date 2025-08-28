package io.reactivex.internal.operators.completable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.M;
import v7.d;

public final class n implements b, Runnable, d {
    public final d b;
    public final M c;
    public b d;
    public volatile boolean e;

    public n(d d0, M m0) {
        super();
        this.b = d0;
        this.c = m0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.e = true;
        this.c.scheduleDirect(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e;
    }

    @Override  // v7.d
    public void onComplete() {
        if(this.e) {
            return;
        }
        this.b.onComplete();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        if(this.e) {
            a.onError(throwable0);
            return;
        }
        this.b.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override
    public void run() {
        this.d.dispose();
        this.d = DisposableHelper.DISPOSED;
    }
}

