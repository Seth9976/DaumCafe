package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.M;
import v7.o;

final class FlowableSkipLastTimed.SkipLastTimedSubscriber extends AtomicInteger implements d, o {
    volatile boolean cancelled;
    final boolean delayError;
    volatile boolean done;
    final c downstream;
    Throwable error;
    final b queue;
    final AtomicLong requested;
    final M scheduler;
    private static final long serialVersionUID = -5677354903406201275L;
    final long time;
    final TimeUnit unit;
    d upstream;

    public FlowableSkipLastTimed.SkipLastTimedSubscriber(c c0, long v, TimeUnit timeUnit0, M m0, int v1, boolean z) {
        super();
        this.requested = new AtomicLong();
        this.downstream = c0;
        this.time = v;
        this.unit = timeUnit0;
        this.scheduler = m0;
        this.queue = new b(v1);
        this.delayError = z;
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, c c0, boolean z2) {
        if(this.cancelled) {
            this.queue.clear();
            return true;
        }
        if(z) {
            if(!z2) {
                Throwable throwable1 = this.error;
                if(throwable1 != null) {
                    this.queue.clear();
                    c0.onError(throwable1);
                    return true;
                }
                if(z1) {
                    c0.onComplete();
                    return true;
                }
            }
            else if(z1) {
                Throwable throwable0 = this.error;
                if(throwable0 != null) {
                    c0.onError(throwable0);
                    return true;
                }
                c0.onComplete();
                return true;
            }
        }
        return false;
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        b b0 = this.queue;
        boolean z = this.delayError;
        TimeUnit timeUnit0 = this.unit;
        M m0 = this.scheduler;
        long v = this.time;
        int v1 = 1;
        do {
            long v2 = this.requested.get();
            long v3;
            for(v3 = 0L; v3 != v2; ++v3) {
                boolean z1 = this.done;
                Long long0 = (Long)b0.peek();
                boolean z2 = long0 == null;
                boolean z3 = z2 || ((long)long0) <= m0.now(timeUnit0) - v ? z2 : true;
                if(this.checkTerminated(z1, z3, c0, z)) {
                    return;
                }
                if(z3) {
                    break;
                }
                b0.poll();
                c0.onNext(b0.poll());
            }
            if(v3 != 0L) {
                io.reactivex.internal.util.c.produced(this.requested, v3);
            }
            v1 = this.addAndGet(-v1);
        }
        while(v1 != 0);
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
        Long long0 = this.scheduler.now(this.unit);
        this.queue.offer(long0, object0);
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

