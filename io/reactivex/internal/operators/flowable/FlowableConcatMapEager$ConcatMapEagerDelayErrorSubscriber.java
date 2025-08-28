package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscribers.InnerQueuedSubscriber;
import io.reactivex.internal.subscribers.g;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

final class FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber extends AtomicInteger implements g, d, o {
    volatile boolean cancelled;
    volatile InnerQueuedSubscriber current;
    volatile boolean done;
    final c downstream;
    final ErrorMode errorMode;
    final AtomicThrowable errors;
    final A7.o mapper;
    final int maxConcurrency;
    final int prefetch;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xC4F2239CA563EAB1L;
    final b subscribers;
    d upstream;

    public FlowableConcatMapEager.ConcatMapEagerDelayErrorSubscriber(c c0, A7.o o0, int v, int v1, ErrorMode errorMode0) {
        super();
        this.downstream = c0;
        this.mapper = o0;
        this.maxConcurrency = v;
        this.prefetch = v1;
        this.errorMode = errorMode0;
        this.subscribers = new b(Math.min(v1, v));
        this.errors = new AtomicThrowable();
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        if(this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.cancel();
        this.drainAndCancel();
    }

    public void cancelAll() {
        InnerQueuedSubscriber innerQueuedSubscriber0 = this.current;
        this.current = null;
        if(innerQueuedSubscriber0 != null) {
            innerQueuedSubscriber0.cancel();
        }
        InnerQueuedSubscriber innerQueuedSubscriber1;
        while((innerQueuedSubscriber1 = (InnerQueuedSubscriber)this.subscribers.poll()) != null) {
            innerQueuedSubscriber1.cancel();
        }
    }

    @Override  // io.reactivex.internal.subscribers.g
    public void drain() {
        boolean z1;
        Object object0;
        int v4;
        long v2;
        InnerQueuedSubscriber innerQueuedSubscriber1;
        if(this.getAndIncrement() != 0) {
            return;
        }
        InnerQueuedSubscriber innerQueuedSubscriber0 = this.current;
        c c0 = this.downstream;
        ErrorMode errorMode0 = this.errorMode;
        int v = 1;
        while(true) {
            long v1 = this.requested.get();
            if(innerQueuedSubscriber0 == null) {
                if(errorMode0 != ErrorMode.END && ((Throwable)this.errors.get()) != null) {
                    this.cancelAll();
                    c0.onError(this.errors.terminate());
                    return;
                }
                boolean z = this.done;
                innerQueuedSubscriber1 = (InnerQueuedSubscriber)this.subscribers.poll();
                if(z && innerQueuedSubscriber1 == null) {
                    Throwable throwable0 = this.errors.terminate();
                    if(throwable0 != null) {
                        c0.onError(throwable0);
                        return;
                    }
                    c0.onComplete();
                    return;
                }
                if(innerQueuedSubscriber1 != null) {
                    this.current = innerQueuedSubscriber1;
                }
            }
            else {
                innerQueuedSubscriber1 = innerQueuedSubscriber0;
            }
            if(innerQueuedSubscriber1 == null) {
                v4 = v;
                z1 = false;
                v2 = 0L;
            }
            else {
                C7.o o0 = innerQueuedSubscriber1.queue();
                if(o0 == null) {
                    v4 = v;
                    z1 = false;
                    v2 = 0L;
                }
                else {
                    v2 = 0L;
                    while(true) {
                        int v3 = Long.compare(v2, v1);
                        v4 = v;
                        if(v3 != 0) {
                            if(this.cancelled) {
                                this.cancelAll();
                                return;
                            }
                            if(errorMode0 == ErrorMode.IMMEDIATE && ((Throwable)this.errors.get()) != null) {
                                this.current = null;
                                innerQueuedSubscriber1.cancel();
                                this.cancelAll();
                                c0.onError(this.errors.terminate());
                                return;
                            }
                            try {
                                object0 = o0.poll();
                            }
                            catch(Throwable throwable1) {
                                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                                this.current = null;
                                innerQueuedSubscriber1.cancel();
                                this.cancelAll();
                                c0.onError(throwable1);
                                return;
                            }
                            if(innerQueuedSubscriber1.isDone() && object0 == null) {
                                this.current = null;
                                this.upstream.request(1L);
                                innerQueuedSubscriber1 = null;
                                z1 = true;
                                break;
                            }
                            else if(object0 != null) {
                                c0.onNext(object0);
                                ++v2;
                                innerQueuedSubscriber1.requestOne();
                                v = v4;
                                continue;
                            }
                        }
                        z1 = false;
                        break;
                    }
                    if(v3 == 0) {
                        if(this.cancelled) {
                            this.cancelAll();
                            return;
                        }
                        if(errorMode0 == ErrorMode.IMMEDIATE && ((Throwable)this.errors.get()) != null) {
                            this.current = null;
                            innerQueuedSubscriber1.cancel();
                            this.cancelAll();
                            c0.onError(this.errors.terminate());
                            return;
                        }
                        if(innerQueuedSubscriber1.isDone() && o0.isEmpty()) {
                            this.current = null;
                            this.upstream.request(1L);
                            innerQueuedSubscriber1 = null;
                            z1 = true;
                        }
                    }
                }
            }
            if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                this.requested.addAndGet(-v2);
            }
            if(z1) {
                innerQueuedSubscriber0 = innerQueuedSubscriber1;
                v = v4;
            }
            else {
                v = this.addAndGet(-v4);
                if(v == 0) {
                    return;
                }
                innerQueuedSubscriber0 = innerQueuedSubscriber1;
            }
        }
    }

    public void drainAndCancel() {
        if(this.getAndIncrement() == 0) {
            while(true) {
                this.cancelAll();
                if(this.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }

    @Override  // io.reactivex.internal.subscribers.g
    public void innerComplete(InnerQueuedSubscriber innerQueuedSubscriber0) {
        innerQueuedSubscriber0.setDone();
        this.drain();
    }

    @Override  // io.reactivex.internal.subscribers.g
    public void innerError(InnerQueuedSubscriber innerQueuedSubscriber0, Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            innerQueuedSubscriber0.setDone();
            if(this.errorMode != ErrorMode.END) {
                this.upstream.cancel();
            }
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.internal.subscribers.g
    public void innerNext(InnerQueuedSubscriber innerQueuedSubscriber0, Object object0) {
        if(innerQueuedSubscriber0.queue().offer(object0)) {
            this.drain();
            return;
        }
        innerQueuedSubscriber0.cancel();
        this.innerError(innerQueuedSubscriber0, new MissingBackpressureException());
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        oe.b b0;
        try {
            b0 = (oe.b)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null Publisher");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
            return;
        }
        InnerQueuedSubscriber innerQueuedSubscriber0 = new InnerQueuedSubscriber(this, this.prefetch);
        if(this.cancelled) {
            return;
        }
        this.subscribers.offer(innerQueuedSubscriber0);
        b0.subscribe(innerQueuedSubscriber0);
        if(this.cancelled) {
            innerQueuedSubscriber0.cancel();
            this.drainAndCancel();
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request((this.maxConcurrency == 0x7FFFFFFF ? 0x7FFFFFFFFFFFFFFFL : ((long)this.maxConcurrency)));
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

