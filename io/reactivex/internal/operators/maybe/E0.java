package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import v7.q;
import v7.t;

public final class e0 extends q {
    public final Future b;
    public final long c;
    public final TimeUnit d;

    public e0(Future future0, long v, TimeUnit timeUnit0) {
        super();
        this.b = future0;
        this.c = v;
        this.d = timeUnit0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        Object object0;
        b b0 = c.empty();
        t0.onSubscribe(b0);
        if(!b0.isDisposed()) {
            try {
                long v = this.c;
                Future future0 = this.b;
                if(Long.compare(v, 0L) <= 0) {
                    object0 = future0.get();
                    goto label_17;
                }
                else {
                    object0 = future0.get(v, this.d);
                    goto label_17;
                label_11:
                    if(throwable0 instanceof ExecutionException) {
                        goto label_12;
                    }
                    goto label_13;
                }
                return;
            }
            catch(Throwable throwable0) {
                goto label_11;
            }
        label_12:
            throwable0 = throwable0.getCause();
        label_13:
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            if(!b0.isDisposed()) {
                t0.onError(throwable0);
                return;
            label_17:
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
}

