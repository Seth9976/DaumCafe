package io.reactivex.internal.operators.flowable;

import A7.q;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class FlowableRetryPredicate.RetrySubscriber extends AtomicInteger implements o {
    final c downstream;
    final q predicate;
    long produced;
    long remaining;
    final SubscriptionArbiter sa;
    private static final long serialVersionUID = 0x9D7D8E56979D0010L;
    final b source;

    public FlowableRetryPredicate.RetrySubscriber(c c0, long v, q q0, SubscriptionArbiter subscriptionArbiter0, b b0) {
        super();
        this.downstream = c0;
        this.sa = subscriptionArbiter0;
        this.source = b0;
        this.predicate = q0;
        this.remaining = v;
    }

    @Override  // v7.o
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        long v = this.remaining;
        if(v != 0x7FFFFFFFFFFFFFFFL) {
            this.remaining = v - 1L;
        }
        if(v == 0L) {
            this.downstream.onError(throwable0);
            return;
        }
        try {
            if(!this.predicate.test(throwable0)) {
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable1) {
            io.reactivex.exceptions.c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
    label_13:
        this.downstream.onError(throwable0);
        return;
    label_15:
        this.subscribeNext();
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

