package io.reactivex.internal.operators.parallel;

import A7.c;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscribers.DeferredScalarSubscriber;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import oe.d;

final class ParallelReduce.ParallelReduceSubscriber extends DeferredScalarSubscriber {
    Object accumulator;
    boolean done;
    final c reducer;
    private static final long serialVersionUID = 8200530050639449080L;

    public ParallelReduce.ParallelReduceSubscriber(oe.c c0, Object object0, c c1) {
        super(c0);
        this.accumulator = object0;
        this.reducer = c1;
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void cancel() {
        super.cancel();
        this.upstream.cancel();
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            Object object0 = this.accumulator;
            this.accumulator = null;
            this.complete(object0);
        }
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.accumulator = null;
        this.downstream.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscribers.DeferredScalarSubscriber
    public void onNext(Object object0) {
        if(!this.done) {
            try {
                this.accumulator = N.requireNonNull(this.reducer.apply(this.accumulator, object0), "The reducer returned a null value");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.cancel();
                this.onError(throwable0);
            }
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

