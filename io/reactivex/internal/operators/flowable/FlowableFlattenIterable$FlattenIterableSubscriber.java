package io.reactivex.internal.operators.flowable;

import C7.l;
import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.h;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableFlattenIterable.FlattenIterableSubscriber extends BasicIntQueueSubscription implements o {
    volatile boolean cancelled;
    int consumed;
    Iterator current;
    volatile boolean done;
    final c downstream;
    final AtomicReference error;
    int fusionMode;
    final int limit;
    final A7.o mapper;
    final int prefetch;
    C7.o queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xD508CC0E16FCE595L;
    d upstream;

    public FlowableFlattenIterable.FlattenIterableSubscriber(c c0, A7.o o0, int v) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.prefetch = v;
        this.limit = v - (v >> 2);
        this.error = new AtomicReference();
        this.requested = new AtomicLong();
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, c c0, C7.o o0) {
        if(this.cancelled) {
            this.current = null;
            o0.clear();
            return true;
        }
        if(z) {
            if(((Throwable)this.error.get()) != null) {
                Throwable throwable0 = h.terminate(this.error);
                this.current = null;
                o0.clear();
                c0.onError(throwable0);
                return true;
            }
            if(z1) {
                c0.onComplete();
                return true;
            }
        }
        return false;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void clear() {
        this.current = null;
        this.queue.clear();
    }

    public void consumedOne(boolean z) {
        if(z) {
            int v = this.consumed + 1;
            if(v == this.limit) {
                this.consumed = 0;
                this.upstream.request(((long)v));
                return;
            }
            this.consumed = v;
        }
    }

    public void drain() {
        Object object2;
        Object object0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        C7.o o0 = this.queue;
        boolean z = this.fusionMode != 1;
        Iterator iterator0 = this.current;
        int v = 1;
        while(true) {
            if(iterator0 == null) {
                try {
                    boolean z1 = this.done;
                    object0 = o0.poll();
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    this.upstream.cancel();
                    h.addThrowable(this.error, throwable0);
                    Throwable throwable1 = h.terminate(this.error);
                    this.current = null;
                    o0.clear();
                    c0.onError(throwable1);
                    return;
                }
                if(this.checkTerminated(z1, object0 == null, c0, o0)) {
                    return;
                }
                if(object0 != null) {
                    try {
                        iterator0 = ((Iterable)this.mapper.apply(object0)).iterator();
                        if(iterator0.hasNext()) {
                            goto label_35;
                        }
                        else {
                            goto label_32;
                        }
                        goto label_36;
                    }
                    catch(Throwable throwable2) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable2);
                        this.upstream.cancel();
                        h.addThrowable(this.error, throwable2);
                        c0.onError(h.terminate(this.error));
                        return;
                    }
                label_32:
                    this.consumedOne(z);
                    iterator0 = null;
                    continue;
                label_35:
                    this.current = iterator0;
                }
            }
        label_36:
            if(iterator0 == null) {
            label_75:
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
            else {
                long v1 = this.requested.get();
                long v2 = 0L;
                while(v2 != v1) {
                    if(this.checkTerminated(this.done, false, c0, o0)) {
                        return;
                    }
                    try {
                        Object object1 = iterator0.next();
                        object2 = N.requireNonNull(object1, "The iterator returned a null value");
                    }
                    catch(Throwable throwable3) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable3);
                        this.current = null;
                        this.upstream.cancel();
                        h.addThrowable(this.error, throwable3);
                        c0.onError(h.terminate(this.error));
                        return;
                    }
                    c0.onNext(object2);
                    if(this.checkTerminated(this.done, false, c0, o0)) {
                        return;
                    }
                    try {
                        ++v2;
                        if(!iterator0.hasNext()) {
                            goto label_65;
                        }
                        goto label_69;
                    }
                    catch(Throwable throwable4) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable4);
                        this.current = null;
                        this.upstream.cancel();
                        h.addThrowable(this.error, throwable4);
                        c0.onError(h.terminate(this.error));
                        return;
                    }
                label_65:
                    this.consumedOne(z);
                    this.current = null;
                    iterator0 = null;
                    break;
                label_69:
                    if(false) {
                        break;
                    }
                }
                if(v2 == v1 && this.checkTerminated(this.done, o0.isEmpty() && iterator0 == null, c0, o0)) {
                    return;
                }
                if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                    this.requested.addAndGet(-v2);
                }
                if(iterator0 != null) {
                    goto label_75;
                }
            }
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public boolean isEmpty() {
        return this.current == null && this.queue.isEmpty();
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
        if(!this.done && h.addThrowable(this.error, throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        if(this.fusionMode == 0 && !this.queue.offer(object0)) {
            this.onError(new MissingBackpressureException("Queue is full?!"));
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            if(d0 instanceof l) {
                int v = ((l)d0).requestFusion(3);
                if(v == 1) {
                    this.fusionMode = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    return;
                }
                if(v == 2) {
                    this.fusionMode = 2;
                    this.queue = (l)d0;
                    this.downstream.onSubscribe(this);
                    d0.request(((long)this.prefetch));
                    return;
                }
            }
            this.queue = new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            d0.request(((long)this.prefetch));
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public Object poll() {
        Iterator iterator0 = this.current;
        while(iterator0 == null) {
            Object object0 = this.queue.poll();
            if(object0 == null) {
                return null;
            }
            iterator0 = ((Iterable)this.mapper.apply(object0)).iterator();
            if(iterator0.hasNext()) {
                this.current = iterator0;
                if(true) {
                    break;
                }
            }
            else {
                iterator0 = null;
            }
        }
        Object object1 = iterator0.next();
        Object object2 = N.requireNonNull(object1, "The iterator returned a null value");
        if(!iterator0.hasNext()) {
            this.current = null;
        }
        return object2;
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }

    @Override  // io.reactivex.internal.subscriptions.BasicIntQueueSubscription
    public int requestFusion(int v) {
        return (v & 1) == 0 || this.fusionMode != 1 ? 0 : 1;
    }
}

