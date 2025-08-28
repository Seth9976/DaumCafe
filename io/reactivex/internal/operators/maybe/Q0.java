package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.Q;
import v7.t;

public final class q0 implements b, t {
    public final Q b;
    public b c;

    public q0(Q q0) {
        super();
        this.b = q0;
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
        this.b.onSuccess(Boolean.TRUE);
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
        this.b.onSuccess(Boolean.FALSE);
    }
}

