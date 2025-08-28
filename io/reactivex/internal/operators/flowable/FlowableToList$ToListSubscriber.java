package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import oe.c;
import oe.d;
import v7.o;

final class FlowableToList.ToListSubscriber extends DeferredScalarSubscription implements d, o {
    private static final long serialVersionUID = 0x8F1DAA7383126210L;
    d upstream;

    public FlowableToList.ToListSubscriber(c c0, Collection collection0) {
        super(c0);
        this.value = collection0;
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription, oe.d
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        this.complete(this.value);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.value = null;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        Collection collection0 = (Collection)this.value;
        if(collection0 != null) {
            collection0.add(object0);
        }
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

