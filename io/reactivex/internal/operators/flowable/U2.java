package io.reactivex.internal.operators.flowable;

import A7.c;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.o;
import v7.t;

public final class u2 implements b, o {
    public final t b;
    public final c c;
    public Object d;
    public d e;
    public boolean f;

    public u2(t t0, c c0) {
        super();
        this.b = t0;
        this.c = c0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.e.cancel();
        this.f = true;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.f;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.f) {
            return;
        }
        this.f = true;
        Object object0 = this.d;
        t t0 = this.b;
        if(object0 != null) {
            t0.onSuccess(object0);
            return;
        }
        t0.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.f) {
            a.onError(throwable0);
            return;
        }
        this.f = true;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.f) {
            return;
        }
        Object object1 = this.d;
        if(object1 == null) {
            this.d = object0;
            return;
        }
        try {
            this.d = N.requireNonNull(this.c.apply(object1, object0), "The reducer returned a null value");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.e.cancel();
            this.onError(throwable0);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.e, d0)) {
            this.e = d0;
            this.b.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

