package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import v7.Q;

public final class g0 implements Q {
    public final Q b;
    public final o c;

    public g0(Q q0, o o0) {
        super();
        this.b = q0;
        this.c = o0;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        this.b.onSubscribe(b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        Object object1;
        try {
            object1 = N.requireNonNull(this.c.apply(object0), "The mapper function returned a null value.");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.onError(throwable0);
            return;
        }
        this.b.onSuccess(object1);
    }
}

