package io.reactivex.internal.operators.parallel;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

public final class v implements d, o {
    public final c b;
    public final A7.o c;
    public d d;
    public boolean e;

    public v(c c0, A7.o o0) {
        super();
        this.b = c0;
        this.c = o0;
    }

    @Override  // oe.d
    public void cancel() {
        this.d.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.e) {
            return;
        }
        this.e = true;
        this.b.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.e) {
            a.onError(throwable0);
            return;
        }
        this.e = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        Object object1;
        if(this.e) {
            return;
        }
        try {
            object1 = N.requireNonNull(this.c.apply(object0), "The mapper returned a null value");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.cancel();
            this.onError(throwable0);
            return;
        }
        this.b.onNext(object1);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            this.d = d0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.d.request(v);
    }
}

