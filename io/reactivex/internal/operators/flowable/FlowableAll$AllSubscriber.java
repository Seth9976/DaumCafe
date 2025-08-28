package io.reactivex.internal.operators.flowable;

import A7.q;
import F7.a;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;
import v7.o;

final class FlowableAll.AllSubscriber extends DeferredScalarSubscription implements o {
    boolean done;
    final q predicate;
    private static final long serialVersionUID = 0xCF22718DF50C3F8BL;
    d upstream;

    public FlowableAll.AllSubscriber(c c0, q q0) {
        super(c0);
        this.predicate = q0;
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.complete(Boolean.TRUE);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        try {
            if(!this.predicate.test(object0)) {
                goto label_9;
            }
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
        }
        return;
    label_9:
        this.done = true;
        this.upstream.cancel();
        this.complete(Boolean.FALSE);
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

