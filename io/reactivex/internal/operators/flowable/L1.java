package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

public final class l1 implements d, o {
    public final c b;
    public d c;

    public l1(c c0) {
        super();
        this.b = c0;
    }

    @Override  // oe.d
    public void cancel() {
        this.c.cancel();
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
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.c.request(v);
    }
}

