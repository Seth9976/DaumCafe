package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.L;
import v7.o;

final class FlowableThrottleLatest.ThrottleLatestSubscriber extends AtomicInteger implements Runnable, d, o {
    volatile boolean cancelled;
    volatile boolean done;
    final c downstream;
    final boolean emitLast;
    long emitted;
    Throwable error;
    final AtomicReference latest;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x8CDC3D32432535EAL;
    final long timeout;
    volatile boolean timerFired;
    boolean timerRunning;
    final TimeUnit unit;
    d upstream;
    final L worker;

    public FlowableThrottleLatest.ThrottleLatestSubscriber(c c0, long v, TimeUnit timeUnit0, L l0, boolean z) {
        super();
        this.downstream = c0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.worker = l0;
        this.emitLast = z;
        this.latest = new AtomicReference();
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        this.worker.dispose();
        if(this.getAndIncrement() == 0) {
            this.latest.lazySet(null);
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference0 = this.latest;
        AtomicLong atomicLong0 = this.requested;
        c c0 = this.downstream;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                atomicReference0.lazySet(null);
                return;
            }
            boolean z = this.done;
            if(z && this.error != null) {
                atomicReference0.lazySet(null);
                c0.onError(this.error);
                this.worker.dispose();
                return;
            }
            boolean z1 = atomicReference0.get() == null;
            if(z) {
                if(z1 || !this.emitLast) {
                    atomicReference0.lazySet(null);
                    c0.onComplete();
                }
                else {
                    Object object0 = atomicReference0.getAndSet(null);
                    long v1 = this.emitted;
                    if(v1 == atomicLong0.get()) {
                        c0.onError(new MissingBackpressureException("Could not emit final value due to lack of requests"));
                    }
                    else {
                        this.emitted = v1 + 1L;
                        c0.onNext(object0);
                        c0.onComplete();
                    }
                }
                this.worker.dispose();
                return;
            }
            if(!z1) {
                if(this.timerRunning && !this.timerFired) {
                    goto label_37;
                }
            }
            else if(this.timerFired) {
                this.timerRunning = false;
                this.timerFired = false;
                goto label_37;
            }
            else {
            label_37:
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            Object object1 = atomicReference0.getAndSet(null);
            long v2 = this.emitted;
            if(v2 == atomicLong0.get()) {
                break;
            }
            c0.onNext(object1);
            this.emitted = v2 + 1L;
            this.timerFired = false;
            this.timerRunning = true;
            this.worker.schedule(this, this.timeout, this.unit);
        }
        this.upstream.cancel();
        c0.onError(new MissingBackpressureException("Could not emit value due to lack of requests"));
        this.worker.dispose();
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
        this.latest.set(object0);
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
        }
    }

    @Override
    public void run() {
        this.timerFired = true;
        this.drain();
    }
}

