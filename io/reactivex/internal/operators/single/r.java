package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.Q;

public final class r implements b, Q {
    public Q b;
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

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.c = DisposableHelper.DISPOSED;
        Q q0 = this.b;
        if(q0 != null) {
            this.b = null;
            q0.onError(throwable0);
        }
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.c = DisposableHelper.DISPOSED;
        Q q0 = this.b;
        if(q0 != null) {
            this.b = null;
            q0.onSuccess(object0);
        }
    }
}

