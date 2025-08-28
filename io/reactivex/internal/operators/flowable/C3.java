package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.o;
import v7.t;

public final class c3 implements b, o {
    public final t b;
    public d c;
    public boolean d;
    public Object e;

    public c3(t t0) {
        super();
        this.b = t0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.c.cancel();
        this.c = SubscriptionHelper.CANCELLED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.c == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.d) {
            return;
        }
        this.d = true;
        this.c = SubscriptionHelper.CANCELLED;
        Object object0 = this.e;
        this.e = null;
        t t0 = this.b;
        if(object0 == null) {
            t0.onComplete();
            return;
        }
        t0.onSuccess(object0);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.d) {
            a.onError(throwable0);
            return;
        }
        this.d = true;
        this.c = SubscriptionHelper.CANCELLED;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.d) {
            return;
        }
        if(this.e != null) {
            this.d = true;
            this.c.cancel();
            this.c = SubscriptionHelper.CANCELLED;
            IllegalArgumentException illegalArgumentException0 = new IllegalArgumentException("Sequence contains more than one element!");
            this.b.onError(illegalArgumentException0);
            return;
        }
        this.e = object0;
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.c, d0)) {
            this.c = d0;
            this.b.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

