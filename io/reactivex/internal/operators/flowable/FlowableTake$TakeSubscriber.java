package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import oe.c;
import oe.d;
import v7.o;

final class FlowableTake.TakeSubscriber extends AtomicBoolean implements d, o {
    boolean done;
    final c downstream;
    final long limit;
    long remaining;
    private static final long serialVersionUID = 0xB1C6F93BAB30AD81L;
    d upstream;

    public FlowableTake.TakeSubscriber(c c0, long v) {
        super();
        this.downstream = c0;
        this.limit = v;
        this.remaining = v;
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            this.downstream.onComplete();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(!this.done) {
            this.done = true;
            this.upstream.cancel();
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.done) {
            long v = this.remaining;
            this.remaining = v - 1L;
            if(v > 0L) {
                this.downstream.onNext(object0);
                if(v - 1L == 0L) {
                    this.upstream.cancel();
                    this.onComplete();
                }
            }
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            if(this.limit == 0L) {
                d0.cancel();
                this.done = true;
                EmptySubscription.complete(this.downstream);
                return;
            }
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(!SubscriptionHelper.validate(v)) {
            return;
        }
        if(!this.get() && this.compareAndSet(false, true) && v >= this.limit) {
            this.upstream.request(0x7FFFFFFFFFFFFFFFL);
            return;
        }
        this.upstream.request(v);
    }
}

