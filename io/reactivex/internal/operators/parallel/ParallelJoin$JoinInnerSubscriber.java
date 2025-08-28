package io.reactivex.internal.operators.parallel;

import C7.n;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class ParallelJoin.JoinInnerSubscriber extends AtomicReference implements o {
    final int limit;
    final ParallelJoin.JoinSubscriptionBase parent;
    final int prefetch;
    long produced;
    volatile n queue;
    private static final long serialVersionUID = 8410034718427740355L;

    public ParallelJoin.JoinInnerSubscriber(ParallelJoin.JoinSubscriptionBase parallelJoin$JoinSubscriptionBase0, int v) {
        super();
        this.parent = parallelJoin$JoinSubscriptionBase0;
        this.prefetch = v;
        this.limit = v - (v >> 2);
    }

    public boolean cancel() {
        return SubscriptionHelper.cancel(this);
    }

    public n getQueue() {
        n n0 = this.queue;
        if(n0 == null) {
            n0 = new SpscArrayQueue(this.prefetch);
            this.queue = n0;
        }
        return n0;
    }

    @Override  // v7.o
    public void onComplete() {
        this.parent.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.parent.onNext(this, object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, ((long)this.prefetch));
    }

    public void request(long v) {
        long v1 = this.produced + v;
        if(v1 >= ((long)this.limit)) {
            this.produced = 0L;
            ((d)this.get()).request(v1);
            return;
        }
        this.produced = v1;
    }

    public void requestOne() {
        long v = this.produced + 1L;
        if(v == ((long)this.limit)) {
            this.produced = 0L;
            ((d)this.get()).request(v);
            return;
        }
        this.produced = v;
    }
}

