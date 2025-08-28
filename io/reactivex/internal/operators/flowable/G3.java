package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

public final class g3 implements d, o {
    public final c b;
    public long c;
    public d d;

    public g3(c c0, long v) {
        super();
        this.b = c0;
        this.c = v;
    }

    @Override  // oe.d
    public void cancel() {
        this.d.cancel();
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
        long v = this.c;
        if(v != 0L) {
            this.c = v - 1L;
            return;
        }
        this.b.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.d, d0)) {
            long v = this.c;
            this.d = d0;
            this.b.onSubscribe(this);
            d0.request(v);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.d.request(v);
    }
}

