package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

public final class p2 implements d, o {
    public final c b;
    public final o2 c;
    public d d;

    public p2(c c0, o2 o20) {
        super();
        this.b = c0;
        this.c = o20;
    }

    @Override  // oe.d
    public void cancel() {
        this.d.cancel();
        this.c.dispose();
    }

    @Override  // v7.o
    public void onComplete() {
        this.b.onComplete();
        this.c.dispose();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
        this.c.dispose();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.b.onNext(object0);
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

