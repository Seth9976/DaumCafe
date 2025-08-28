package io.reactivex.internal.operators.maybe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import java.util.concurrent.Callable;
import v7.q;
import v7.t;

public final class b0 extends q implements Callable {
    public final Callable b;

    public b0(Callable callable0) {
        super();
        this.b = callable0;
    }

    @Override
    public Object call() {
        return this.b.call();
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        Object object0;
        b b0 = c.empty();
        t0.onSubscribe(b0);
        if(!b0.isDisposed()) {
            try {
                object0 = this.b.call();
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                if(!b0.isDisposed()) {
                    t0.onError(throwable0);
                    return;
                }
                a.onError(throwable0);
                return;
            }
            if(!b0.isDisposed()) {
                if(object0 == null) {
                    t0.onComplete();
                    return;
                }
                t0.onSuccess(object0);
            }
        }
    }
}

