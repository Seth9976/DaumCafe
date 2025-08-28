package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import java.util.concurrent.Callable;
import v7.a;
import v7.d;

public final class w extends a {
    public final Callable b;

    public w(Callable callable0) {
        super();
        this.b = callable0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        b b0 = c.empty();
        d0.onSubscribe(b0);
        try {
            this.b.call();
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

