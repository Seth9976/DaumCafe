package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.processors.l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import oe.c;
import oe.d;
import v7.o;

final class FlowableWindow.WindowExactSubscriber extends AtomicInteger implements Runnable, d, o {
    final int bufferSize;
    final c downstream;
    long index;
    final AtomicBoolean once;
    private static final long serialVersionUID = 0xDF2B87CA96D85153L;
    final long size;
    d upstream;
    l window;

    public FlowableWindow.WindowExactSubscriber(c c0, long v, int v1) {
        super(1);
        this.downstream = c0;
        this.size = v;
        this.once = new AtomicBoolean();
        this.bufferSize = v1;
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
        l0.onNext(object0);
        if(v + 1L == this.size) {
            this.index = 0L;
            this.window = null;
            l0.onComplete();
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
            long v1 = io.reactivex.internal.util.c.multiplyCap(this.size, v);
            this.upstream.request(v1);
        }
    }

    @Override
    public void run() {
        if(this.decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}

