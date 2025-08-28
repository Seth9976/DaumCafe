package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.l;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.a;
import oe.c;
import oe.d;
import v7.o;

final class FlowableWindow.WindowOverlapSubscriber extends AtomicInteger implements Runnable, d, o {
    final int bufferSize;
    volatile boolean cancelled;
    volatile boolean done;
    final c downstream;
    Throwable error;
    final AtomicBoolean firstRequest;
    long index;
    final AtomicBoolean once;
    long produced;
    final b queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 2428527070996323976L;
    final long size;
    final long skip;
    d upstream;
    final ArrayDeque windows;
    final AtomicInteger wip;

    public FlowableWindow.WindowOverlapSubscriber(c c0, long v, long v1, int v2) {
        super(1);
        this.downstream = c0;
        this.size = v;
        this.skip = v1;
        this.queue = new b(v2);
        this.windows = new ArrayDeque();
        this.once = new AtomicBoolean();
        this.firstRequest = new AtomicBoolean();
        this.requested = new AtomicLong();
        this.wip = new AtomicInteger();
        this.bufferSize = v2;
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        if(this.once.compareAndSet(false, true)) {
            this.run();
        }
    }

    public boolean checkTerminated(boolean z, boolean z1, c c0, b b0) {
        if(this.cancelled) {
            b0.clear();
            return true;
        }
        if(z) {
            Throwable throwable0 = this.error;
            if(throwable0 != null) {
                b0.clear();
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
        if(this.wip.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        b b0 = this.queue;
        int v = 1;
        do {
            long v1 = this.requested.get();
            long v2 = 0L;
            int v3;
            while((v3 = Long.compare(v2, v1)) != 0) {
                boolean z = this.done;
                l l0 = (l)b0.poll();
                if(this.checkTerminated(z, l0 == null, c0, b0)) {
                    return;
                }
                if(l0 == null) {
                    break;
                }
                c0.onNext(l0);
                ++v2;
            }
            if(v3 == 0 && this.checkTerminated(this.done, b0.isEmpty(), c0, b0)) {
                return;
            }
            if(v2 != 0L && v1 != 0x7FFFFFFFFFFFFFFFL) {
                this.requested.addAndGet(-v2);
            }
            v = this.wip.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        for(Object object0: this.windows) {
            ((a)object0).onComplete();
        }
        this.windows.clear();
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            F7.a.onError(throwable0);
            return;
        }
        for(Object object0: this.windows) {
            ((a)object0).onError(throwable0);
        }
        this.windows.clear();
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        long v = this.index;
        if(v == 0L && !this.cancelled) {
            this.getAndIncrement();
            l l0 = l.create(this.bufferSize, this);
            this.windows.offer(l0);
            this.queue.offer(l0);
            this.drain();
        }
        for(Object object1: this.windows) {
            ((a)object1).onNext(object0);
        }
        long v1 = this.produced + 1L;
        if(v1 == this.size) {
            this.produced = v1 - this.skip;
            a a0 = (a)this.windows.poll();
            if(a0 != null) {
                a0.onComplete();
            }
        }
        else {
            this.produced = v1;
        }
        if(v + 1L == this.skip) {
            this.index = 0L;
            return;
        }
        this.index = v + 1L;
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            if(this.firstRequest.get() || !this.firstRequest.compareAndSet(false, true)) {
                long v2 = io.reactivex.internal.util.c.multiplyCap(this.skip, v);
                this.upstream.request(v2);
            }
            else {
                long v1 = io.reactivex.internal.util.c.multiplyCap(this.skip, v - 1L);
                this.upstream.request(io.reactivex.internal.util.c.addCap(this.size, v1));
            }
            this.drain();
        }
    }

    @Override
    public void run() {
        if(this.decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}

