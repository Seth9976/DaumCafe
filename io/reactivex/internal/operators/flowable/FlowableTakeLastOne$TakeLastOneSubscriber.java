package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

final class FlowableTakeLastOne.TakeLastOneSubscriber extends DeferredScalarSubscription implements o {
    private static final long serialVersionUID = 0xB41E4D724D48F046L;
    d upstream;

    public FlowableTakeLastOne.TakeLastOneSubscriber(c c0) {
        super(c0);
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        Object object0 = this.value;
        if(object0 != null) {
            this.complete(object0);
            return;
        }
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.value = null;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.value = object0;
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

