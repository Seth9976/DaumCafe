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

final class FlowableTakeLastTimed.TakeLastTimedSubscriber extends AtomicInteger implements d, o {
    volatile boolean cancelled;
    final long count;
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

    public FlowableTakeLastTimed.TakeLastTimedSubscriber(c c0, long v, long v1, TimeUnit timeUnit0, M m0, int v2, boolean z) {
        super();
        this.requested = new AtomicLong();
        this.downstream = c0;
        this.count = v;
        this.time = v1;
        this.unit = timeUnit0;
        this.scheduler = m0;
        this.queue = new b(v2);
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

    public boolean checkTerminated(boolean z, c c0, boolean z1) {
        if(this.cancelled) {
            this.queue.clear();
            return true;
        }
        if(!z1) {
            Throwable throwable1 = this.error;
            if(throwable1 != null) {
                this.queue.clear();
                c0.onError(throwable1);
                return true;
            }
            if(z) {
                c0.onComplete();
                return true;
            }
        }
        else if(z) {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                c0.onError(throwable0);
                return true;
            }
            c0.onComplete();
            return true;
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
        int v = 1;
        do {
            if(this.done) {
                if(this.checkTerminated(b0.isEmpty(), c0, z)) {
                    return;
                }
                long v1 = this.requested.get();
                for(long v2 = 0L; true; ++v2) {
                    if(this.checkTerminated(b0.peek() == null, c0, z)) {
                        return;
                    }
                    if(v1 == v2) {
                        if(v2 != 0L) {
                            io.reactivex.internal.util.c.produced(this.requested, v2);
                        }
                        break;
                    }
                    b0.poll();
                    c0.onNext(b0.poll());
                }
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // v7.o
    public void onComplete() {
        this.trim(this.scheduler.now(this.unit), this.queue);
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.delayError) {
            this.trim(this.scheduler.now(this.unit), this.queue);
        }
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        long v = this.scheduler.now(this.unit);
        this.queue.offer(v, object0);
        this.trim(v, this.queue);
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

    public void trim(long v, b b0) {
        long v1 = this.time;
        long v2 = this.count;
        boolean z = Long.compare(v2, 0x7FFFFFFFFFFFFFFFL) == 0;
        while(!b0.isEmpty() && (((long)(((Long)b0.peek()))) < v - v1 || !z && ((long)(b0.size() >> 1)) > v2)) {
            b0.poll();
            b0.poll();
        }
    }
}

