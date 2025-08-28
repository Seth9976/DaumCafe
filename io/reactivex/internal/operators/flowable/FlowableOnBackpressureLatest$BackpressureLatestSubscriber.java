package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableOnBackpressureLatest.BackpressureLatestSubscriber extends AtomicInteger implements d, o {
    volatile boolean cancelled;
    final AtomicReference current;
    volatile boolean done;
    final c downstream;
    Throwable error;
    final AtomicLong requested;
    private static final long serialVersionUID = 163080509307634843L;
    d upstream;

    public FlowableOnBackpressureLatest.BackpressureLatestSubscriber(c c0) {
        super();
        this.requested = new AtomicLong();
        this.current = new AtomicReference();
        this.downstream = c0;
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if(this.getAndIncrement() == 0) {
                this.current.lazySet(null);
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, c c0, AtomicReference atomicReference0) {
        if(this.cancelled) {
            atomicReference0.lazySet(null);
            return true;
        }
        if(z) {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                atomicReference0.lazySet(null);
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

    public void drain() {
        boolean z;
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        AtomicLong atomicLong0 = this.requested;
        AtomicReference atomicReference0 = this.current;
        int v = 1;
        do {
            long v1;
            for(v1 = 0L; true; ++v1) {
                z = false;
                if(Long.compare(v1, atomicLong0.get()) == 0) {
                    break;
                }
                boolean z1 = this.done;
                Object object0 = atomicReference0.getAndSet(null);
                if(this.checkTerminated(z1, object0 == null, c0, atomicReference0)) {
                    return;
                }
                if(object0 == null) {
                    break;
                }
                c0.onNext(object0);
            }
            if(v1 == atomicLong0.get()) {
                boolean z2 = this.done;
                if(atomicReference0.get() == null) {
                    z = true;
                }
                if(this.checkTerminated(z2, z, c0, atomicReference0)) {
                    return;
                }
            }
            if(v1 != 0L) {
                io.reactivex.internal.util.c.produced(atomicLong0, v1);
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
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
        this.current.lazySet(object0);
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
            this.drain();
        }
    }
}

