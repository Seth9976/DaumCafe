package io.reactivex.internal.subscribers;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

public abstract class DeferredScalarSubscriber extends DeferredScalarSubscription implements o {
    protected boolean hasValue;
    private static final long serialVersionUID = 0x296B17EDCF9C299FL;
    protected d upstream;

    public DeferredScalarSubscriber(c c0) {
        super(c0);
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.hasValue) {
            this.complete(this.value);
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
    public abstract void onNext(Object arg1);

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

