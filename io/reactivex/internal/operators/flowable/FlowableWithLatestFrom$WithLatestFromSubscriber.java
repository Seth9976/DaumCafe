package io.reactivex.internal.operators.flowable;

import A7.c;
import C7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;

final class FlowableWithLatestFrom.WithLatestFromSubscriber extends AtomicReference implements a, d {
    final c combiner;
    final oe.c downstream;
    final AtomicReference other;
    final AtomicLong requested;
    private static final long serialVersionUID = -312246233408980075L;
    final AtomicReference upstream;

    public FlowableWithLatestFrom.WithLatestFromSubscriber(oe.c c0, c c1) {
        super();
        this.upstream = new AtomicReference();
        this.requested = new AtomicLong();
        this.other = new AtomicReference();
        this.downstream = c0;
        this.combiner = c1;
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        SubscriptionHelper.cancel(this.other);
    }

    @Override  // C7.a
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onComplete();
    }

    @Override  // C7.a
    public void onError(Throwable throwable0) {
        SubscriptionHelper.cancel(this.other);
        this.downstream.onError(throwable0);
    }

    @Override  // C7.a
    public void onNext(Object object0) {
        if(!this.tryOnNext(object0)) {
            ((d)this.upstream.get()).request(1L);
        }
    }

    @Override  // C7.a
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, d0);
    }

    public void otherError(Throwable throwable0) {
        SubscriptionHelper.cancel(this.upstream);
        this.downstream.onError(throwable0);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
    }

    public boolean setOther(d d0) {
        return SubscriptionHelper.setOnce(this.other, d0);
    }

    @Override  // C7.a
    public boolean tryOnNext(Object object0) {
        Object object2;
        Object object1 = this.get();
        if(object1 != null) {
            try {
                object2 = N.requireNonNull(this.combiner.apply(object0, object1), "The combiner returned a null value");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.cancel();
                this.downstream.onError(throwable0);
                return false;
            }
            this.downstream.onNext(object2);
            return true;
        }
        return false;
    }
}

