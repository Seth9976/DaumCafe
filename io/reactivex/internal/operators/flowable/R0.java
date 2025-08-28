package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.EmptyComponent;
import oe.c;
import oe.d;
import v7.o;

public final class r0 implements d, o {
    public c b;
    public d c;

    @Override  // oe.d
    public void cancel() {
        d d0 = this.c;
        this.c = EmptyComponent.INSTANCE;
        this.b = EmptyComponent.asSubscriber();
        d0.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        c c0 = this.b;
        this.c = EmptyComponent.INSTANCE;
        this.b = EmptyComponent.asSubscriber();
        c0.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        c c0 = this.b;
        this.c = EmptyComponent.INSTANCE;
        this.b = EmptyComponent.asSubscriber();
        c0.onError(throwable0);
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

