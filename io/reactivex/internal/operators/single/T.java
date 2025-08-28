package io.reactivex.internal.operators.single;

import A7.g;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.Q;

public final class t implements b, Q {
    public final Q b;
    public final g c;
    public b d;

    public t(Q q0, g g0) {
        super();
        this.b = q0;
        this.c = g0;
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
        this.b.onSuccess(object0);
        try {
            this.c.accept(object0);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            a.onError(throwable0);
        }
    }
}

