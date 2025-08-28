package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import v7.Q;

public final class z implements Q {
    public final Q b;
    public final A c;

    public z(A a0, Q q0) {
        super();
        this.c = a0;
        this.b = q0;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        try {
            this.c.c.accept(throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
        }
        this.b.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        this.b.onSubscribe(b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.b.onSuccess(object0);
    }
}

