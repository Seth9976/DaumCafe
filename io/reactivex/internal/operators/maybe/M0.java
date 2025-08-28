package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.d;
import v7.t;

public final class m0 implements b, t {
    public final d b;
    public b c;

    public m0(d d0) {
        super();
        this.b = d0;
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

    @Override  // v7.t
    public void onComplete() {
        this.c = DisposableHelper.DISPOSED;
        this.b.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.c = DisposableHelper.DISPOSED;
        this.b.onError(throwable0);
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
        this.b.onComplete();
    }
}

