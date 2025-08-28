package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import v7.Q;
import v7.t;

public final class h implements b, t {
    public final Q b;
    public final Object c;
    public b d;

    public h(Q q0, Object object0) {
        super();
        this.b = q0;
        this.c = object0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.dispose();
        this.d = DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override  // v7.t
    public void onComplete() {
        this.d = DisposableHelper.DISPOSED;
        this.b.onSuccess(Boolean.FALSE);
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.d = DisposableHelper.DISPOSED;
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
        this.d = DisposableHelper.DISPOSED;
        Boolean boolean0 = Boolean.valueOf(N.equals(object0, this.c));
        this.b.onSuccess(boolean0);
    }
}

