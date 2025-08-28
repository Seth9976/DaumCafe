package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.d;

public final class l implements b, d {
    public d b;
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

    @Override  // v7.d
    public void onComplete() {
        this.c = DisposableHelper.DISPOSED;
        d d0 = this.b;
        if(d0 != null) {
            this.b = null;
            d0.onComplete();
        }
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.c = DisposableHelper.DISPOSED;
        d d0 = this.b;
        if(d0 != null) {
            this.b = null;
            d0.onError(throwable0);
        }
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }
}

