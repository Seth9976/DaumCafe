package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

public final class p3 implements o {
    public final c b;
    public final b c;
    public final SubscriptionArbiter d;
    public boolean e;

    public p3(c c0, b b0) {
        super();
        this.b = c0;
        this.c = b0;
        this.e = true;
        this.d = new SubscriptionArbiter(false);
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.e) {
            this.e = false;
            this.c.subscribe(this);
            return;
        }
        this.b.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.e) {
            this.e = false;
        }
        this.b.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        this.d.setSubscription(d0);
    }
}

