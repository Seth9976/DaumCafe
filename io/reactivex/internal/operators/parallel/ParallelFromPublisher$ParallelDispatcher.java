package io.reactivex.internal.operators.parallel;

import C7.l;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLongArray;
import oe.c;
import oe.d;
import v7.o;

final class ParallelFromPublisher.ParallelDispatcher extends AtomicInteger implements o {
    volatile boolean cancelled;
    volatile boolean done;
    final long[] emissions;
    Throwable error;
    int index;
    final int limit;
    final int prefetch;
    int produced;
    C7.o queue;
    final AtomicLongArray requests;
    private static final long serialVersionUID = 0xC1F51E0C5F2F71A7L;
    int sourceMode;
    final AtomicInteger subscriberCount;
    final c[] subscribers;
    d upstream;

    public ParallelFromPublisher.ParallelDispatcher(c[] arr_c, int v) {
        super();
        this.subscriberCount = new AtomicInteger();
        this.subscribers = arr_c;
        this.prefetch = v;
        this.limit = v - (v >> 2);
        int v1 = arr_c.length + arr_c.length;
        AtomicLongArray atomicLongArray0 = new AtomicLongArray(v1 + 1);
        this.requests = atomicLongArray0;
        atomicLongArray0.lazySet(v1, ((long)arr_c.length));
        this.emissions = new long[arr_c.length];
    }

    public void cancel(int v) {
        if(this.requests.decrementAndGet(v) == 0L) {
            this.cancelled = true;
            this.upstream.cancel();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        if(this.sourceMode == 1) {
            this.drainSync();
            return;
        }
        this.drainAsync();
    }

    public void drainAsync() {
        Object object0;
        C7.o o0 = this.queue;
        c[] arr_c = this.subscribers;
        AtomicLongArray atomicLongArray0 = this.requests;
        long[] arr_v = this.emissions;
        int v = this.index;
        int v1 = this.produced;
        int v2 = 1;
        while(true) {
            int v3 = 0;
            int v4 = 0;
            do {
                if(this.cancelled) {
                    o0.clear();
                    return;
                }
                boolean z = this.done;
                if(z) {
                    Throwable throwable0 = this.error;
                    if(throwable0 != null) {
                        o0.clear();
                        while(v3 < arr_c.length) {
                            arr_c[v3].onError(throwable0);
                            ++v3;
                        }
                        return;
                    }
                }
                boolean z1 = o0.isEmpty();
                if(z && z1) {
                    while(v3 < arr_c.length) {
                        arr_c[v3].onComplete();
                        ++v3;
                    }
                    return;
                }
                if(z1) {
                    break;
                }
                long v5 = atomicLongArray0.get(v);
                long v6 = arr_v[v];
                if(v5 == v6 || atomicLongArray0.get(arr_v.length + v) != 0L) {
                label_52:
                    ++v4;
                }
                else {
                    try {
                        object0 = o0.poll();
                    }
                    catch(Throwable throwable1) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable1);
                        this.upstream.cancel();
                        while(v3 < arr_c.length) {
                            arr_c[v3].onError(throwable1);
                            ++v3;
                        }
                        return;
                    }
                    if(object0 == null) {
                        break;
                    }
                    else {
                        arr_c[v].onNext(object0);
                        arr_v[v] = v6 + 1L;
                        ++v1;
                        if(v1 == this.limit) {
                            this.upstream.request(((long)v1));
                            v1 = 0;
                        }
                        v4 = 0;
                        goto label_53;
                    }
                    goto label_52;
                }
            label_53:
                ++v;
                v = v == arr_v.length ? 0 : v + 1;
            }
            while(v4 != arr_v.length);
            int v7 = this.get();
            if(v7 == v2) {
                this.index = v;
                this.produced = v1;
                v2 = this.addAndGet(-v2);
                if(v2 != 0) {
                    continue;
                }
                return;
            }
            v2 = v7;
        }
    }

    public void drainSync() {
        Object object0;
        C7.o o0 = this.queue;
        c[] arr_c = this.subscribers;
        AtomicLongArray atomicLongArray0 = this.requests;
        long[] arr_v = this.emissions;
        int v = this.index;
        int v1 = 1;
        while(true) {
            int v2 = 0;
            int v3 = 0;
            do {
                if(this.cancelled) {
                    o0.clear();
                    return;
                }
                if(o0.isEmpty()) {
                    while(v2 < arr_c.length) {
                        arr_c[v2].onComplete();
                        ++v2;
                    }
                    return;
                }
                long v4 = atomicLongArray0.get(v);
                long v5 = arr_v[v];
                if(v4 == v5 || atomicLongArray0.get(arr_v.length + v) != 0L) {
                    ++v3;
                }
                else {
                    try {
                        object0 = o0.poll();
                    }
                    catch(Throwable throwable0) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable0);
                        this.upstream.cancel();
                        while(v2 < arr_c.length) {
                            arr_c[v2].onError(throwable0);
                            ++v2;
                        }
                        return;
                    }
                    if(object0 == null) {
                        while(v2 < arr_c.length) {
                            arr_c[v2].onComplete();
                            ++v2;
                        }
                        return;
                    }
                    arr_c[v].onNext(object0);
                    arr_v[v] = v5 + 1L;
                    v3 = 0;
                }
                ++v;
                v = v == arr_v.length ? 0 : v + 1;
            }
            while(v3 != arr_v.length);
            int v6 = this.get();
            if(v6 == v1) {
                this.index = v;
                v1 = this.addAndGet(-v1);
                if(v1 != 0) {
                    continue;
                }
                return;
            }
            v1 = v6;
        }
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.sourceMode == 0 && !this.queue.offer(object0)) {
            this.upstream.cancel();
            this.onError(new MissingBackpressureException("Queue is full?"));
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(7);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.setupSubscribers();
                    this.drain();
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
                    this.queue = (l)d0;
                    this.setupSubscribers();
                    d0.request(((long)this.prefetch));
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.setupSubscribers();
            d0.request(((long)this.prefetch));
        }
    }

    public void setupSubscribers() {
        c[] arr_c = this.subscribers;
        for(int v = 0; v < arr_c.length && !this.cancelled; ++v) {
            this.subscriberCount.lazySet(v + 1);
            arr_c[v].onSubscribe(new r(this, v, arr_c.length));
        }
    }
}

