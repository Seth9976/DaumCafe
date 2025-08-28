package io.reactivex.internal.operators.parallel;

import A7.o;
import C7.a;
import io.reactivex.exceptions.c;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;

public final class u implements a, d {
    public final a b;
    public final o c;
    public d d;
    public boolean e;

    public u(a a0, o o0) {
        super();
        this.b = a0;
        this.c = o0;
    }

    @Override  // oe.d
    public void cancel() {
        this.d.cancel();
    }

    @Override  // C7.a
    public void onComplete() {
        if(this.e) {
            return;
        }
        this.e = true;
        this.b.onComplete();
    }

    @Override  // C7.a
    public void onError(Throwable throwable0) {
        if(this.e) {
            F7.a.onError(throwable0);
            return;
        }
        this.e = true;
        this.b.onError(throwable0);
    }

    @Override  // C7.a
    public void onNext(Object object0) {
        Object object1;
        if(this.e) {
            return;
        }
        try {
            object1 = N.requireNonNull(this.c.apply(object0), "The mapper returned a null value");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.cancel();
            this.onError(throwable0);
            return;
        }
        this.b.onNext(object1);
    }

    @Override  // C7.a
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

    @Override  // C7.a
    public boolean tryOnNext(Object object0) {
        if(this.e) {
            return false;
        }
        try {
            Object object1 = N.requireNonNull(this.c.apply(object0), "The mapper returned a null value");
            return this.b.tryOnNext(object1);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.cancel();
            this.onError(throwable0);
            return false;
        }
    }
}

