package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import oe.c;
import oe.d;
import v7.o;

final class FlowableBuffer.PublisherBufferSkipSubscriber extends AtomicInteger implements d, o {
    Collection buffer;
    final Callable bufferSupplier;
    boolean done;
    final c downstream;
    int index;
    private static final long serialVersionUID = 0xB20F5B5413D80C8FL;
    final int size;
    final int skip;
    d upstream;

    public FlowableBuffer.PublisherBufferSkipSubscriber(c c0, int v, int v1, Callable callable0) {
        super();
        this.downstream = c0;
        this.size = v;
        this.skip = v1;
        this.bufferSupplier = callable0;
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        Collection collection0 = this.buffer;
        this.buffer = null;
        if(collection0 != null) {
            this.downstream.onNext(collection0);
        }
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.buffer = null;
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        Collection collection0 = this.buffer;
        int v = this.index + 1;
        if(this.index == 0) {
            try {
                collection0 = (Collection)N.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
                this.buffer = collection0;
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.cancel();
                this.onError(throwable0);
                return;
            }
        }
        if(collection0 != null) {
            collection0.add(object0);
            if(collection0.size() == this.size) {
                this.buffer = null;
                this.downstream.onNext(collection0);
            }
        }
        if(v == this.skip) {
            v = 0;
        }
        this.index = v;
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
            if(this.get() == 0 && this.compareAndSet(0, 1)) {
                long v1 = io.reactivex.internal.util.c.addCap(io.reactivex.internal.util.c.multiplyCap(v, this.size), io.reactivex.internal.util.c.multiplyCap(this.skip - this.size, v - 1L));
                this.upstream.request(v1);
                return;
            }
            this.upstream.request(io.reactivex.internal.util.c.multiplyCap(this.skip, v));
        }
    }
}

