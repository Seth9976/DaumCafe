package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.Q;
import v7.o;

public final class b0 implements b, o {
    public final Q b;
    public d c;
    public long d;

    public b0(Q q0) {
        super();
        this.b = q0;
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
        this.c = SubscriptionHelper.CANCELLED;
        this.b.onSuccess(this.d);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.c = SubscriptionHelper.CANCELLED;
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        ++this.d;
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

