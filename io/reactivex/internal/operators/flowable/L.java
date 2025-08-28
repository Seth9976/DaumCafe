package io.reactivex.internal.operators.flowable;

import A7.q;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.Q;
import v7.o;

public final class l implements b, o {
    public final Q b;
    public final q c;
    public d d;
    public boolean e;

    public l(Q q0, q q1) {
        super();
        this.b = q0;
        this.c = q1;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.cancel();
        this.d = SubscriptionHelper.CANCELLED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.e) {
            return;
        }
        this.e = true;
        this.d = SubscriptionHelper.CANCELLED;
        this.b.onSuccess(Boolean.TRUE);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.e) {
            a.onError(throwable0);
            return;
        }
        this.e = true;
        this.d = SubscriptionHelper.CANCELLED;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.e) {
            return;
        }
        try {
            if(!this.c.test(object0)) {
                goto label_10;
            }
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.d.cancel();
            this.d = SubscriptionHelper.CANCELLED;
            this.onError(throwable0);
        }
        return;
    label_10:
        this.e = true;
        this.d.cancel();
        this.d = SubscriptionHelper.CANCELLED;
        this.b.onSuccess(Boolean.FALSE);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            this.d = d0;
            this.b.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

