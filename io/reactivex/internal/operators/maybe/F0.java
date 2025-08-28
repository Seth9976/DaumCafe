package io.reactivex.internal.operators.maybe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import java.util.concurrent.Callable;
import v7.q;
import v7.t;

public final class f0 extends q implements Callable {
    public final Runnable b;

    public f0(Runnable runnable0) {
        super();
        this.b = runnable0;
    }

    @Override
    public Object call() {
        this.b.run();
        return null;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        b b0 = c.empty();
        t0.onSubscribe(b0);
        if(!b0.isDisposed()) {
            try {
                this.b.run();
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
                t0.onComplete();
            }
        }
    }
}

