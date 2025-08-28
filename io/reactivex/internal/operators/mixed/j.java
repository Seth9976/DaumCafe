package io.reactivex.internal.operators.mixed;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.Q;
import v7.d;
import v7.t;
import v7.y;

public final class j implements b, Q, d, t {
    public final Q b;
    public b c;

    public j(Q q0) {
        super();
        this.b = q0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.c.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c.isDisposed();
    }

    @Override  // v7.t, v7.d
    public void onComplete() {
        this.b.onSuccess(y.createOnComplete());
    }

    @Override  // v7.Q, v7.t, v7.d
    public void onError(Throwable throwable0) {
        y y0 = y.createOnError(throwable0);
        this.b.onSuccess(y0);
    }

    @Override  // v7.Q, v7.t, v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // v7.Q, v7.t
    public void onSuccess(Object object0) {
        y y0 = y.createOnNext(object0);
        this.b.onSuccess(y0);
    }
}

