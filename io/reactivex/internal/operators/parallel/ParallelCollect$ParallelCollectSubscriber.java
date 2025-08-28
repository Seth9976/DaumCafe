package io.reactivex.internal.operators.parallel;

import A7.b;
import F7.a;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.c;
import oe.d;

final class ParallelCollect.ParallelCollectSubscriber extends DeferredScalarSubscriber {
    Object collection;
    final b collector;
    boolean done;
    private static final long serialVersionUID = 0xBDD6D15FD25180FCL;

    public ParallelCollect.ParallelCollectSubscriber(c c0, Object object0, b b0) {
        super(c0);
        this.collection = object0;
        this.collector = b0;
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        Object object0 = this.collection;
        this.collection = null;
        this.complete(object0);
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.collection = null;
        this.downstream.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        try {
            this.collector.accept(this.collection, object0);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.cancel();
            this.onError(throwable0);
        }
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}

