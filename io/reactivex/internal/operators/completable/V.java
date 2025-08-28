package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import v7.a;
import v7.d;

public final class v extends a {
    public final A7.a b;

    public v(A7.a a0) {
        super();
        this.b = a0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        b b0 = c.empty();
        d0.onSubscribe(b0);
        try {
            this.b.run();
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            if(!b0.isDisposed()) {
                d0.onError(throwable0);
                return;
            }
            F7.a.onError(throwable0);
            return;
        }
        if(!b0.isDisposed()) {
            d0.onComplete();
        }
    }
}

