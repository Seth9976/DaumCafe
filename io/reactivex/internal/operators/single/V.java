package io.reactivex.internal.operators.single;

import A7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.Q;

public final class v implements b, Q {
    public final Q b;
    public final a c;
    public b d;

    public v(Q q0, a a0) {
        super();
        this.b = q0;
        this.c = a0;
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
        try {
            this.c.run();
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            F7.a.onError(throwable1);
        }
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
            this.c.run();
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            F7.a.onError(throwable0);
        }
    }
}

