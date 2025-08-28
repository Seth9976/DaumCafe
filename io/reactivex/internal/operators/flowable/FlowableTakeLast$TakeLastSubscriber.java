package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

final class FlowableTakeLast.TakeLastSubscriber extends ArrayDeque implements d, o {
    volatile boolean cancelled;
    final int count;
    volatile boolean done;
    final c downstream;
    final AtomicLong requested;
    private static final long serialVersionUID = 7240042530241604978L;
    d upstream;
    final AtomicInteger wip;

    public FlowableTakeLast.TakeLastSubscriber(c c0, int v) {
        super();
        this.requested = new AtomicLong();
        this.wip = new AtomicInteger();
        this.downstream = c0;
        this.count = v;
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    public void drain() {
        if(this.wip.getAndIncrement() == 0) {
            c c0 = this.downstream;
            long v = this.requested.get();
            while(true) {
                if(this.cancelled) {
                    return;
                }
                if(this.done) {
                    long v1;
                    for(v1 = 0L; v1 != v; ++v1) {
                        if(this.cancelled) {
                            return;
                        }
                        Object object0 = this.poll();
                        if(object0 == null) {
                            c0.onComplete();
                            return;
                        }
                        c0.onNext(object0);
                    }
                    if(v1 != 0L && v != 0x7FFFFFFFFFFFFFFFL) {
                        v = this.requested.addAndGet(-v1);
                    }
                }
                if(this.wip.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.count == this.size()) {
            this.poll();
        }
        this.offer(object0);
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

