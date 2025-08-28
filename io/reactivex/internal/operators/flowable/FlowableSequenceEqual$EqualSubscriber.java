package io.reactivex.internal.operators.flowable;

import C7.l;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableSequenceEqual.EqualSubscriber extends AtomicReference implements o {
    volatile boolean done;
    final int limit;
    final X2 parent;
    final int prefetch;
    long produced;
    volatile C7.o queue;
    private static final long serialVersionUID = 4804128302091633067L;
    int sourceMode;

    public FlowableSequenceEqual.EqualSubscriber(X2 x20, int v) {
        super();
        this.parent = x20;
        this.limit = v - (v >> 2);
        this.prefetch = v;
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    public void clear() {
        C7.o o0 = this.queue;
        if(o0 != null) {
            o0.clear();
        }
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.parent.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.innerError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.sourceMode == 0 && !this.queue.offer(object0)) {
            this.onError(new MissingBackpressureException());
            return;
        }
        this.parent.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this, d0)) {
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(3);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.parent.drain();
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
                    this.queue = (l)d0;
                    d0.request(((long)this.prefetch));
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            d0.request(((long)this.prefetch));
        }
    }

    public void request() {
        if(this.sourceMode != 1) {
            long v = this.produced + 1L;
            if(v >= ((long)this.limit)) {
                this.produced = 0L;
                ((d)this.get()).request(v);
                return;
            }
            this.produced = v;
        }
    }
}

