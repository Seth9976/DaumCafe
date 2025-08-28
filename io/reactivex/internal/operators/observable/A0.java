package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.H;
import v7.Q;

public final class a0 implements b, H {
    public final Q b;
    public b c;
    public long d;

    public a0(Q q0) {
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

    @Override  // v7.H
    public void onComplete() {
        this.c = DisposableHelper.DISPOSED;
        this.b.onSuccess(this.d);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.c = DisposableHelper.DISPOSED;
        this.b.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        ++this.d;
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }
}

