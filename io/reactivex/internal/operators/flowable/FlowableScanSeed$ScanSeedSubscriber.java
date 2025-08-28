package io.reactivex.internal.operators.flowable;

import A7.c;
import C7.n;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.d;
import v7.o;

final class FlowableScanSeed.ScanSeedSubscriber extends AtomicInteger implements d, o {
    final c accumulator;
    volatile boolean cancelled;
    int consumed;
    volatile boolean done;
    final oe.c downstream;
    Throwable error;
    final int limit;
    final int prefetch;
    final n queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xE7578DD9D682051BL;
    d upstream;
    Object value;

    public FlowableScanSeed.ScanSeedSubscriber(oe.c c0, c c1, Object object0, int v) {
        super();
        this.downstream = c0;
        this.accumulator = c1;
        this.value = object0;
        this.prefetch = v;
        this.limit = v - (v >> 2);
        SpscArrayQueue spscArrayQueue0 = new SpscArrayQueue(v);
        this.queue = spscArrayQueue0;
        spscArrayQueue0.offer(object0);
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        if(this.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        oe.c c0 = this.downstream;
        n n0 = this.queue;
        int v = this.limit;
        int v1 = this.consumed;
        int v2 = 1;
        do {
            long v3 = this.requested.get();
            long v4 = 0L;
            int v5;
            while((v5 = Long.compare(v4, v3)) != 0) {
                if(this.cancelled) {
                    n0.clear();
                    return;
                }
                boolean z = this.done;
                if(z) {
                    Throwable throwable0 = this.error;
                    if(throwable0 != null) {
                        n0.clear();
                        c0.onError(throwable0);
                        return;
                    }
                }
                Object object0 = n0.poll();
                if(z && object0 == null) {
                    c0.onComplete();
                    return;
                }
                if(object0 == null) {
                    break;
                }
                c0.onNext(object0);
                ++v4;
                if(v1 + 1 == v) {
                    this.upstream.request(((long)v));
                    v1 = 0;
                }
                else {
                    ++v1;
                }
            }
            if(v5 == 0 && this.done) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    n0.clear();
                    c0.onError(throwable1);
                    return;
                }
                if(n0.isEmpty()) {
                    c0.onComplete();
                    return;
                }
            }
            if(v4 != 0L) {
                io.reactivex.internal.util.c.produced(this.requested, v4);
            }
            this.consumed = v1;
            v2 = this.addAndGet(-v2);
        }
        while(v2 != 0);
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        Object object1;
        if(this.done) {
            return;
        }
        try {
            object1 = N.requireNonNull(this.accumulator.apply(this.value, object0), "The accumulator returned a null value");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
            return;
        }
        this.value = object1;
        this.queue.offer(object1);
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(((long)(this.prefetch - 1)));
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }
}

