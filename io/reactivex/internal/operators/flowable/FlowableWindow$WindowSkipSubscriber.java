package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oe.c;
import oe.d;
import v7.o;

final class FlowableWindow.WindowSkipSubscriber extends AtomicInteger implements Runnable, d, o {
    final int bufferSize;
    final c downstream;
    final AtomicBoolean firstRequest;
    long index;
    final AtomicBoolean once;
    private static final long serialVersionUID = 0x85F991EC87D76240L;
    final long size;
    final long skip;
    d upstream;
    l window;

    public FlowableWindow.WindowSkipSubscriber(c c0, long v, long v1, int v2) {
        super(1);
        this.downstream = c0;
        this.size = v;
        this.skip = v1;
        this.once = new AtomicBoolean();
        this.firstRequest = new AtomicBoolean();
        this.bufferSize = v2;
    }

    @Override  // oe.d
    public void cancel() {
        if(this.once.compareAndSet(false, true)) {
            this.run();
        }
    }

    @Override  // v7.o
    public void onComplete() {
        l l0 = this.window;
        if(l0 != null) {
            this.window = null;
            l0.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        l l0 = this.window;
        if(l0 != null) {
            this.window = null;
            l0.onError(throwable0);
        }
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        long v = this.index;
        l l0 = this.window;
        if(v == 0L) {
            this.getAndIncrement();
            l0 = l.create(this.bufferSize, this);
            this.window = l0;
            this.downstream.onNext(l0);
        }
        if(l0 != null) {
            l0.onNext(object0);
        }
        if(v + 1L == this.size) {
            this.window = null;
            l0.onComplete();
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
            if(!this.firstRequest.get() && this.firstRequest.compareAndSet(false, true)) {
                long v1 = io.reactivex.internal.util.c.addCap(io.reactivex.internal.util.c.multiplyCap(this.size, v), io.reactivex.internal.util.c.multiplyCap(this.skip - this.size, v - 1L));
                this.upstream.request(v1);
                return;
            }
            long v2 = io.reactivex.internal.util.c.multiplyCap(this.skip, v);
            this.upstream.request(v2);
        }
    }

    @Override
    public void run() {
        if(this.decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}

