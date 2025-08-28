package io.reactivex.internal.operators.flowable;

import A7.c;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;
import v7.o;

final class FlowableReduce.ReduceSubscriber extends DeferredScalarSubscription implements o {
    final c reducer;
    private static final long serialVersionUID = -4663883003264602070L;
    d upstream;

    public FlowableReduce.ReduceSubscriber(oe.c c0, c c1) {
        super(c0);
        this.reducer = c1;
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
        this.upstream = SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(this.upstream == subscriptionHelper0) {
            return;
        }
        this.upstream = subscriptionHelper0;
        Object object0 = this.value;
        if(object0 != null) {
            this.complete(object0);
            return;
        }
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(this.upstream == subscriptionHelper0) {
            a.onError(throwable0);
            return;
        }
        this.upstream = subscriptionHelper0;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.upstream == SubscriptionHelper.CANCELLED) {
            return;
        }
        Object object1 = this.value;
        if(object1 == null) {
            this.value = object0;
            return;
        }
        try {
            this.value = N.requireNonNull(this.reducer.apply(object1, object0), "The reducer returned a null value");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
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

