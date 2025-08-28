package io.reactivex.internal.operators.flowable;

import A7.g;
import F7.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

final class FlowableOnBackpressureDrop.BackpressureDropSubscriber extends AtomicLong implements d, o {
    boolean done;
    final c downstream;
    final g onDrop;
    private static final long serialVersionUID = -6246093802440953054L;
    d upstream;

    public FlowableOnBackpressureDrop.BackpressureDropSubscriber(c c0, g g0) {
        super();
        this.downstream = c0;
        this.onDrop = g0;
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.downstream.onComplete();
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
        if(this.get() != 0L) {
            this.downstream.onNext(object0);
            io.reactivex.internal.util.c.produced(this, 1L);
            return;
        }
        try {
            this.onDrop.accept(object0);
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.cancel();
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

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this, v);
        }
    }
}

