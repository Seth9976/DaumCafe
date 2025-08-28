package io.reactivex.internal.operators.flowable;

import A7.c;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.Q;
import v7.o;

public final class w2 implements b, o {
    public final Q b;
    public final c c;
    public Object d;
    public d e;

    public w2(Q q0, c c0, Object object0) {
        super();
        this.b = q0;
        this.d = object0;
        this.c = c0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.e.cancel();
        this.e = SubscriptionHelper.CANCELLED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        Object object0 = this.d;
        if(object0 != null) {
            this.d = null;
            this.e = SubscriptionHelper.CANCELLED;
            this.b.onSuccess(object0);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.d != null) {
            this.d = null;
            this.e = SubscriptionHelper.CANCELLED;
            this.b.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        Object object1 = this.d;
        if(object1 != null) {
            try {
                this.d = N.requireNonNull(this.c.apply(object1, object0), "The reducer returned a null value");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.e.cancel();
                this.onError(throwable0);
            }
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

