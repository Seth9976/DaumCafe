package io.reactivex.internal.operators.flowable;

import A7.d;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.M;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import java.util.concurrent.atomic.AtomicInteger;
import oe.b;
import oe.c;
import v7.o;

final class FlowableRetryBiPredicate.RetryBiSubscriber extends AtomicInteger implements o {
    final c downstream;
    final d predicate;
    long produced;
    int retries;
    final SubscriptionArbiter sa;
    private static final long serialVersionUID = 0x9D7D8E56979D0010L;
    final b source;

    public FlowableRetryBiPredicate.RetryBiSubscriber(c c0, d d0, SubscriptionArbiter subscriptionArbiter0, b b0) {
        super();
        this.downstream = c0;
        this.sa = subscriptionArbiter0;
        this.source = b0;
        this.predicate = d0;
    }

    @Override  // v7.o
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        try {
            int v = this.retries + 1;
            this.retries = v;
            if(!((M)this.predicate).test(v, throwable0)) {
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable1) {
            io.reactivex.exceptions.c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
    label_9:
        this.downstream.onError(throwable0);
        return;
    label_11:
        this.subscribeNext();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        ++this.produced;
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(oe.d d0) {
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

