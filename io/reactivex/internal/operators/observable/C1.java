package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.H;
import v7.o;

public final class c1 implements b, o {
    public final H b;
    public d c;

    public c1(H h0) {
        super();
        this.b = h0;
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
        this.b.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.b.onNext(object0);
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

