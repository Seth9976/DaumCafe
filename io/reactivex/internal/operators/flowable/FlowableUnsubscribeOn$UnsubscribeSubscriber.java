package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oe.c;
import oe.d;
import v7.M;
import v7.o;

final class FlowableUnsubscribeOn.UnsubscribeSubscriber extends AtomicBoolean implements d, o {
    final c downstream;
    final M scheduler;
    private static final long serialVersionUID = 0xE16DFCDDD56A9F0L;
    d upstream;

    public FlowableUnsubscribeOn.UnsubscribeSubscriber(c c0, M m0) {
        super();
        this.downstream = c0;
        this.scheduler = m0;
    }

    @Override  // oe.d
    public void cancel() {
        if(this.compareAndSet(false, true)) {
            Q3 q30 = new Q3(this);
            this.scheduler.scheduleDirect(q30);
        }
    }

    @Override  // v7.o
    public void onComplete() {
        if(!this.get()) {
            this.downstream.onComplete();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.get()) {
            a.onError(throwable0);
            return;
        }
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.get()) {
            this.downstream.onNext(object0);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        this.upstream.request(v);
    }
}

