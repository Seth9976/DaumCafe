package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

final class FlowableLimit.LimitSubscriber extends AtomicLong implements d, o {
    final c downstream;
    long remaining;
    private static final long serialVersionUID = 0x1FC17B9FA19967EDL;
    d upstream;

    public FlowableLimit.LimitSubscriber(c c0, long v) {
        super();
        this.downstream = c0;
        this.remaining = v;
        this.lazySet(v);
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.remaining > 0L) {
            this.remaining = 0L;
            this.downstream.onComplete();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.remaining > 0L) {
            this.remaining = 0L;
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        long v = this.remaining;
        if(v > 0L) {
            this.remaining = v - 1L;
            this.downstream.onNext(object0);
            if(v - 1L == 0L) {
                this.upstream.cancel();
                this.downstream.onComplete();
            }
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            if(this.remaining == 0L) {
                d0.cancel();
                EmptySubscription.complete(this.downstream);
                return;
            }
            this.upstream = d0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            long v1;
            while((v1 = this.get()) != 0L) {
                long v2 = v1 > v ? v : v1;
                if(this.compareAndSet(v1, v1 - v2)) {
                    this.upstream.request(v2);
                    return;
                }
            }
        }
    }
}

