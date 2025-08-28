package io.reactivex.internal.operators.flowable;

import A7.e;
import F7.a;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.Collection;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

final class FlowableBuffer.PublisherBufferOverlappingSubscriber extends AtomicLong implements e, d, o {
    final Callable bufferSupplier;
    final ArrayDeque buffers;
    volatile boolean cancelled;
    boolean done;
    final c downstream;
    int index;
    final AtomicBoolean once;
    long produced;
    private static final long serialVersionUID = 0x99B7A13F45FCBC93L;
    final int size;
    final int skip;
    d upstream;

    public FlowableBuffer.PublisherBufferOverlappingSubscriber(c c0, int v, int v1, Callable callable0) {
        super();
        this.downstream = c0;
        this.size = v;
        this.skip = v1;
        this.bufferSupplier = callable0;
        this.once = new AtomicBoolean();
        this.buffers = new ArrayDeque();
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
    }

    @Override  // A7.e
    public boolean getAsBoolean() {
        return this.cancelled;
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        long v = this.produced;
        if(v != 0L) {
            io.reactivex.internal.util.c.produced(this, v);
        }
        io.reactivex.internal.util.o.postComplete(this.downstream, this.buffers, this, this);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.buffers.clear();
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        Collection collection0;
        if(this.done) {
            return;
        }
        ArrayDeque arrayDeque0 = this.buffers;
        int v = this.index + 1;
        if(this.index == 0) {
            try {
                collection0 = (Collection)N.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null buffer");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                this.cancel();
                this.onError(throwable0);
                return;
            }
            arrayDeque0.offer(collection0);
        }
        Collection collection1 = (Collection)arrayDeque0.peek();
        if(collection1 != null && collection1.size() + 1 == this.size) {
            arrayDeque0.poll();
            collection1.add(object0);
            ++this.produced;
            this.downstream.onNext(collection1);
        }
        for(Object object1: arrayDeque0) {
            ((Collection)object1).add(object0);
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
        if(!SubscriptionHelper.validate(v) || io.reactivex.internal.util.o.postCompleteRequest(v, this.downstream, this.buffers, this, this)) {
            return;
        }
        if(!this.once.get() && this.once.compareAndSet(false, true)) {
            long v1 = io.reactivex.internal.util.c.multiplyCap(this.skip, v - 1L);
            this.upstream.request(io.reactivex.internal.util.c.addCap(this.size, v1));
            return;
        }
        long v2 = io.reactivex.internal.util.c.multiplyCap(this.skip, v);
        this.upstream.request(v2);
    }
}

