package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import io.reactivex.subscribers.b;
import java.util.Collection;

public final class A extends b {
    public final B c;

    public A(B b0) {
        super();
        this.c = b0;
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        this.c.onComplete();
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        this.c.onError(throwable0);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        Collection collection0;
        B b0 = this.c;
        b0.getClass();
        try {
            collection0 = (Collection)N.requireNonNull(b0.i.call(), "The buffer supplied is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            b0.cancel();
            b0.d.onError(throwable0);
            return;
        }
        __monitor_enter(b0);
        Collection collection1 = b0.m;
        if(collection1 == null) {
            __monitor_exit(b0);
            return;
        }
        b0.m = collection0;
        __monitor_exit(b0);
        b0.E(collection1, b0);
    }
}

