package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import oe.c;
import oe.d;
import v7.o;

abstract class FlowableRepeatWhen.WhenSourceSubscriber extends SubscriptionArbiter implements o {
    protected final c downstream;
    protected final io.reactivex.processors.c processor;
    private long produced;
    protected final d receiver;
    private static final long serialVersionUID = 0xB238610D1F2E94C0L;

    public FlowableRepeatWhen.WhenSourceSubscriber(c c0, io.reactivex.processors.c c1, d d0) {
        super(false);
        this.downstream = c0;
        this.processor = c1;
        this.receiver = d0;
    }

    public final void again(Object object0) {
        this.setSubscription(EmptySubscription.INSTANCE);
        long v = this.produced;
        if(v != 0L) {
            this.produced = 0L;
            this.produced(v);
        }
        this.receiver.request(1L);
        this.processor.onNext(object0);
    }

    @Override  // io.reactivex.internal.subscriptions.SubscriptionArbiter
    public final void cancel() {
        super.cancel();
        this.receiver.cancel();
    }

    @Override  // v7.o
    public abstract void onComplete();

    @Override  // v7.o
    public abstract void onError(Throwable arg1);

    @Override  // v7.o
    public final void onNext(Object object0) {
        ++this.produced;
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public final void onSubscribe(d d0) {
        this.setSubscription(d0);
    }
}

