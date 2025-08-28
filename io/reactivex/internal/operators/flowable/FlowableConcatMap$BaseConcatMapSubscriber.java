package io.reactivex.internal.operators.flowable;

import C7.l;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import oe.d;
import v7.o;

abstract class FlowableConcatMap.BaseConcatMapSubscriber extends AtomicInteger implements S, d, o {
    volatile boolean active;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final AtomicThrowable errors;
    final FlowableConcatMap.ConcatMapInner inner;
    final int limit;
    final A7.o mapper;
    final int prefetch;
    C7.o queue;
    private static final long serialVersionUID = 0xCF4539C033FBCE45L;
    int sourceMode;
    d upstream;

    public FlowableConcatMap.BaseConcatMapSubscriber(A7.o o0, int v) {
        super();
        this.mapper = o0;
        this.prefetch = v;
        this.limit = v - (v >> 2);
        this.inner = new FlowableConcatMap.ConcatMapInner(this);
        this.errors = new AtomicThrowable();
    }

    @Override  // oe.d
    public abstract void cancel();

    public abstract void drain();

    @Override  // io.reactivex.internal.operators.flowable.S
    public final void innerComplete() {
        this.active = false;
        this.drain();
    }

    @Override  // io.reactivex.internal.operators.flowable.S
    public abstract void innerError(Throwable arg1);

    @Override  // io.reactivex.internal.operators.flowable.S
    public abstract void innerNext(Object arg1);

    @Override  // v7.o
    public final void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public abstract void onError(Throwable arg1);

    @Override  // v7.o
    public final void onNext(Object object0) {
        if(this.sourceMode != 2 && !this.queue.offer(object0)) {
            this.upstream.cancel();
            this.onError(new IllegalStateException("Queue full?!"));
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public final void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(7);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.subscribeActual();
                    this.drain();
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
                    this.queue = (l)d0;
                    this.subscribeActual();
                    d0.request(((long)this.prefetch));
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.subscribeActual();
            d0.request(((long)this.prefetch));
        }
    }

    @Override  // oe.d
    public abstract void request(long arg1);

    public abstract void subscribeActual();
}

