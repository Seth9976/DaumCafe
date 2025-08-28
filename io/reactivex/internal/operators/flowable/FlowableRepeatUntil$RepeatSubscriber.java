package io.reactivex.internal.operators.flowable;

import A7.e;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class FlowableRepeatUntil.RepeatSubscriber extends AtomicInteger implements o {
    final c downstream;
    long produced;
    final SubscriptionArbiter sa;
    private static final long serialVersionUID = 0x9D7D8E56979D0010L;
    final b source;
    final e stop;

    public FlowableRepeatUntil.RepeatSubscriber(c c0, e e0, SubscriptionArbiter subscriptionArbiter0, b b0) {
        super();
        this.downstream = c0;
        this.sa = subscriptionArbiter0;
        this.source = b0;
        this.stop = e0;
    }

    @Override  // v7.o
    public void onComplete() {
        try {
            if(this.stop.getAsBoolean()) {
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
    label_6:
        this.downstream.onComplete();
        return;
    label_8:
        this.subscribeNext();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        ++this.produced;
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        this.sa.setSubscription(d0);
    }

    public void subscribeNext() {
        if(this.getAndIncrement() == 0) {
            int v = 1;
            while(true) {
                if(this.sa.isCancelled()) {
                    return;
                }
                long v1 = this.produced;
                if(v1 != 0L) {
                    this.produced = 0L;
                    this.sa.produced(v1);
                }
                this.source.subscribe(this);
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
        }
    }
}

