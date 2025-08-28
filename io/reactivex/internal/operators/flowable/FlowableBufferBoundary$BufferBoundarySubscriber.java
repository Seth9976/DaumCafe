package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.j;
import v7.o;

final class FlowableBufferBoundary.BufferBoundarySubscriber extends AtomicInteger implements d, o {
    static final class BufferOpenSubscriber extends AtomicReference implements b, o {
        final FlowableBufferBoundary.BufferBoundarySubscriber parent;
        private static final long serialVersionUID = 0x8A0EBA2505783C5AL;

        public BufferOpenSubscriber(FlowableBufferBoundary.BufferBoundarySubscriber flowableBufferBoundary$BufferBoundarySubscriber0) {
            super();
            this.parent = flowableBufferBoundary$BufferBoundarySubscriber0;
        }

        @Override  // io.reactivex.disposables.b
        public void dispose() {
            SubscriptionHelper.cancel(this);
        }

        @Override  // io.reactivex.disposables.b
        public boolean isDisposed() {
            return this.get() == SubscriptionHelper.CANCELLED;
        }

        @Override  // v7.o
        public void onComplete() {
            this.lazySet(SubscriptionHelper.CANCELLED);
            this.parent.openComplete(this);
        }

        @Override  // v7.o
        public void onError(Throwable throwable0) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            this.parent.boundaryError(this, throwable0);
        }

        @Override  // v7.o
        public void onNext(Object object0) {
            this.parent.open(object0);
        }

        @Override  // v7.o
        public void onSubscribe(d d0) {
            SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
        }
    }

    final A7.o bufferClose;
    final oe.b bufferOpen;
    final Callable bufferSupplier;
    Map buffers;
    volatile boolean cancelled;
    volatile boolean done;
    final c downstream;
    long emitted;
    final AtomicThrowable errors;
    long index;
    final io.reactivex.internal.queue.b queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x8A813D2E91500BFCL;
    final a subscribers;
    final AtomicReference upstream;

    public FlowableBufferBoundary.BufferBoundarySubscriber(c c0, oe.b b0, A7.o o0, Callable callable0) {
        super();
        this.downstream = c0;
        this.bufferSupplier = callable0;
        this.bufferOpen = b0;
        this.bufferClose = o0;
        this.queue = new io.reactivex.internal.queue.b(j.bufferSize());
        this.subscribers = new a();
        this.requested = new AtomicLong();
        this.upstream = new AtomicReference();
        this.buffers = new LinkedHashMap();
        this.errors = new AtomicThrowable();
    }

    public void boundaryError(b b0, Throwable throwable0) {
        SubscriptionHelper.cancel(this.upstream);
        this.subscribers.delete(b0);
        this.onError(throwable0);
    }

    @Override  // oe.d
    public void cancel() {
        if(SubscriptionHelper.cancel(this.upstream)) {
            this.cancelled = true;
            this.subscribers.dispose();
            __monitor_enter(this);
            this.buffers = null;
            __monitor_exit(this);
            if(this.getAndIncrement() != 0) {
                this.queue.clear();
            }
        }
    }

    public void close(FlowableBufferBoundary.BufferCloseSubscriber flowableBufferBoundary$BufferCloseSubscriber0, long v) {
        boolean z;
        this.subscribers.delete(flowableBufferBoundary$BufferCloseSubscriber0);
        if(this.subscribers.size() == 0) {
            SubscriptionHelper.cancel(this.upstream);
            z = true;
        }
        else {
            z = false;
        }
        __monitor_enter(this);
        try {
            Map map0 = this.buffers;
            if(map0 != null) {
                Object object0 = map0.remove(v);
                this.queue.offer(object0);
                goto label_15;
            }
            goto label_20;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_15:
        __monitor_exit(this);
        if(z) {
            this.done = true;
        }
        this.drain();
        return;
    label_20:
        __monitor_exit(this);
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        long v = this.emitted;
        c c0 = this.downstream;
        io.reactivex.internal.queue.b b0 = this.queue;
        int v1 = 1;
        do {
            long v2 = this.requested.get();
            int v3;
            while((v3 = Long.compare(v, v2)) != 0) {
                if(this.cancelled) {
                    b0.clear();
                    return;
                }
                boolean z = this.done;
                if(z && this.errors.get() != null) {
                    b0.clear();
                    c0.onError(this.errors.terminate());
                    return;
                }
                Collection collection0 = (Collection)b0.poll();
                if(z && collection0 == null) {
                    c0.onComplete();
                    return;
                }
                if(collection0 == null) {
                    break;
                }
                c0.onNext(collection0);
                ++v;
            }
            if(v3 == 0) {
                if(this.cancelled) {
                    b0.clear();
                    return;
                }
                if(this.done) {
                    if(this.errors.get() != null) {
                        b0.clear();
                        c0.onError(this.errors.terminate());
                        return;
                    }
                    if(b0.isEmpty()) {
                        c0.onComplete();
                        return;
                    }
                }
            }
            this.emitted = v;
            v1 = this.addAndGet(-v1);
        }
        while(v1 != 0);
    }

    @Override  // v7.o
    public void onComplete() {
        this.subscribers.dispose();
        __monitor_enter(this);
        try {
            Map map0 = this.buffers;
            if(map0 != null) {
                for(Object object0: map0.values()) {
                    this.queue.offer(((Collection)object0));
                }
                this.buffers = null;
                goto label_14;
            }
            goto label_18;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_14:
        __monitor_exit(this);
        this.done = true;
        this.drain();
        return;
    label_18:
        __monitor_exit(this);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            this.subscribers.dispose();
            __monitor_enter(this);
            this.buffers = null;
            __monitor_exit(this);
            this.done = true;
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        __monitor_enter(this);
        try {
            Map map0 = this.buffers;
            if(map0 != null) {
                Iterator iterator0 = map0.values().iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_11;
                    }
                    Object object1 = iterator0.next();
                    ((Collection)object1).add(object0);
                }
            }
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_11:
        __monitor_exit(this);
        return;
    label_13:
        __monitor_exit(this);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this.upstream, d0)) {
            BufferOpenSubscriber flowableBufferBoundary$BufferBoundarySubscriber$BufferOpenSubscriber0 = new BufferOpenSubscriber(this);
            this.subscribers.add(flowableBufferBoundary$BufferBoundarySubscriber$BufferOpenSubscriber0);
            this.bufferOpen.subscribe(flowableBufferBoundary$BufferBoundarySubscriber$BufferOpenSubscriber0);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    public void open(Object object0) {
        oe.b b0;
        Collection collection0;
        try {
            collection0 = (Collection)N.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null Collection");
            b0 = (oe.b)N.requireNonNull(this.bufferClose.apply(object0), "The bufferClose returned a null Publisher");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            SubscriptionHelper.cancel(this.upstream);
            this.onError(throwable0);
            return;
        }
        long v = this.index;
        this.index = v + 1L;
        __monitor_enter(this);
        try {
            Map map0 = this.buffers;
            if(map0 != null) {
                map0.put(v, collection0);
                goto label_18;
            }
            goto label_23;
        }
        catch(Throwable throwable1) {
            __monitor_exit(this);
            throw throwable1;
        }
    label_18:
        __monitor_exit(this);
        FlowableBufferBoundary.BufferCloseSubscriber flowableBufferBoundary$BufferCloseSubscriber0 = new FlowableBufferBoundary.BufferCloseSubscriber(this, v);
        this.subscribers.add(flowableBufferBoundary$BufferCloseSubscriber0);
        b0.subscribe(flowableBufferBoundary$BufferCloseSubscriber0);
        return;
    label_23:
        __monitor_exit(this);
    }

    public void openComplete(BufferOpenSubscriber flowableBufferBoundary$BufferBoundarySubscriber$BufferOpenSubscriber0) {
        this.subscribers.delete(flowableBufferBoundary$BufferBoundarySubscriber$BufferOpenSubscriber0);
        if(this.subscribers.size() == 0) {
            SubscriptionHelper.cancel(this.upstream);
            this.done = true;
            this.drain();
        }
    }

    @Override  // oe.d
    public void request(long v) {
        io.reactivex.internal.util.c.add(this.requested, v);
        this.drain();
    }
}

