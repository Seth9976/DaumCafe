package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import oe.c;
import v7.j;

public final class a1 extends j {
    public final Future c;
    public final long d;
    public final TimeUnit e;

    public a1(Future future0, long v, TimeUnit timeUnit0) {
        super();
        this.c = future0;
        this.d = v;
        this.e = timeUnit0;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        Object object0;
        DeferredScalarSubscription deferredScalarSubscription0 = new DeferredScalarSubscription(c0);
        c0.onSubscribe(deferredScalarSubscription0);
        try {
            TimeUnit timeUnit0 = this.e;
            Future future0 = this.c;
            object0 = timeUnit0 == null ? future0.get() : future0.get(this.d, timeUnit0);
            goto label_14;
        }
        catch(Throwable throwable0) {
        }
        io.reactivex.exceptions.c.throwIfFatal(throwable0);
        if(!deferredScalarSubscription0.isCancelled()) {
            c0.onError(throwable0);
        }
        return;
    label_14:
        if(object0 == null) {
            c0.onError(new NullPointerException("The future returned null"));
            return;
        }
        deferredScalarSubscription0.complete(object0);
    }
}

