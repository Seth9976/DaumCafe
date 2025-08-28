package io.reactivex.internal.operators.flowable;

import C7.n;
import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.queue.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.h;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableFlatMap.MergeSubscriber extends AtomicInteger implements d, o {
    static final FlowableFlatMap.InnerSubscriber[] CANCELLED = null;
    static final FlowableFlatMap.InnerSubscriber[] EMPTY = null;
    final int bufferSize;
    volatile boolean cancelled;
    final boolean delayErrors;
    volatile boolean done;
    final c downstream;
    final AtomicThrowable errs;
    long lastId;
    int lastIndex;
    final A7.o mapper;
    final int maxConcurrency;
    volatile n queue;
    final AtomicLong requested;
    int scalarEmitted;
    final int scalarLimit;
    private static final long serialVersionUID = -2117620485640801370L;
    final AtomicReference subscribers;
    long uniqueId;
    d upstream;

    static {
        FlowableFlatMap.MergeSubscriber.EMPTY = new FlowableFlatMap.InnerSubscriber[0];
        FlowableFlatMap.MergeSubscriber.CANCELLED = new FlowableFlatMap.InnerSubscriber[0];
    }

    public FlowableFlatMap.MergeSubscriber(c c0, A7.o o0, boolean z, int v, int v1) {
        super();
        this.errs = new AtomicThrowable();
        AtomicReference atomicReference0 = new AtomicReference();
        this.subscribers = atomicReference0;
        this.requested = new AtomicLong();
        this.downstream = c0;
        this.mapper = o0;
        this.delayErrors = z;
        this.maxConcurrency = v;
        this.bufferSize = v1;
        this.scalarLimit = Math.max(1, v >> 1);
        atomicReference0.lazySet(FlowableFlatMap.MergeSubscriber.EMPTY);
    }

    public boolean addInner(FlowableFlatMap.InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        while(true) {
            FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (FlowableFlatMap.InnerSubscriber[])this.subscribers.get();
            if(arr_flowableFlatMap$InnerSubscriber == FlowableFlatMap.MergeSubscriber.CANCELLED) {
                flowableFlatMap$InnerSubscriber0.dispose();
                return false;
            }
            FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber1 = new FlowableFlatMap.InnerSubscriber[arr_flowableFlatMap$InnerSubscriber.length + 1];
            System.arraycopy(arr_flowableFlatMap$InnerSubscriber, 0, arr_flowableFlatMap$InnerSubscriber1, 0, arr_flowableFlatMap$InnerSubscriber.length);
            arr_flowableFlatMap$InnerSubscriber1[arr_flowableFlatMap$InnerSubscriber.length] = flowableFlatMap$InnerSubscriber0;
            AtomicReference atomicReference0 = this.subscribers;
            do {
                if(atomicReference0.compareAndSet(arr_flowableFlatMap$InnerSubscriber, arr_flowableFlatMap$InnerSubscriber1)) {
                    return true;
                }
            }
            while(atomicReference0.get() == arr_flowableFlatMap$InnerSubscriber);
        }
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.upstream.cancel();
            this.disposeAll();
            if(this.getAndIncrement() == 0) {
                n n0 = this.queue;
                if(n0 != null) {
                    n0.clear();
                }
            }
        }
    }

    public boolean checkTerminate() {
        if(this.cancelled) {
            this.clearScalarQueue();
            return true;
        }
        if(!this.delayErrors && this.errs.get() != null) {
            this.clearScalarQueue();
            Throwable throwable0 = this.errs.terminate();
            if(throwable0 != h.TERMINATED) {
                this.downstream.onError(throwable0);
            }
            return true;
        }
        return false;
    }

    public void clearScalarQueue() {
        n n0 = this.queue;
        if(n0 != null) {
            n0.clear();
        }
    }

    public void disposeAll() {
        FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (FlowableFlatMap.InnerSubscriber[])this.subscribers.get();
        FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber1 = FlowableFlatMap.MergeSubscriber.CANCELLED;
        if(arr_flowableFlatMap$InnerSubscriber != arr_flowableFlatMap$InnerSubscriber1) {
            FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber2 = (FlowableFlatMap.InnerSubscriber[])this.subscribers.getAndSet(arr_flowableFlatMap$InnerSubscriber1);
            if(arr_flowableFlatMap$InnerSubscriber2 != arr_flowableFlatMap$InnerSubscriber1) {
                for(int v = 0; v < arr_flowableFlatMap$InnerSubscriber2.length; ++v) {
                    arr_flowableFlatMap$InnerSubscriber2[v].dispose();
                }
                Throwable throwable0 = this.errs.terminate();
                if(throwable0 != null && throwable0 != h.TERMINATED) {
                    a.onError(throwable0);
                }
            }
        }
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            this.drainLoop();
        }
    }

    public void drainLoop() {
        long v14;
        int v13;
        Object object4;
        int v11;
        c c0 = this.downstream;
        int v = 1;
        while(true) {
            if(this.checkTerminate()) {
                return;
            }
            n n0 = this.queue;
            long v1 = this.requested.get();
            boolean z = v1 == 0x7FFFFFFFFFFFFFFFL;
            long v2 = 0L;
            if(n0 != null) {
                while(true) {
                    long v3 = 0L;
                    Object object0;
                    for(object0 = null; v1 != 0L; object0 = object1) {
                        Object object1 = n0.poll();
                        if(this.checkTerminate()) {
                            return;
                        }
                        if(object1 == null) {
                            object0 = null;
                            break;
                        }
                        c0.onNext(object1);
                        ++v2;
                        ++v3;
                        --v1;
                    }
                    if(v3 != 0L) {
                        v1 = z ? 0x7FFFFFFFFFFFFFFFL : this.requested.addAndGet(-v3);
                    }
                    if(v1 == 0L || object0 == null) {
                        break;
                    }
                }
            }
            boolean z1 = this.done;
            n n1 = this.queue;
            FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (FlowableFlatMap.InnerSubscriber[])this.subscribers.get();
            int v4 = arr_flowableFlatMap$InnerSubscriber.length;
            if(z1 && (n1 == null || n1.isEmpty()) && v4 == 0) {
                Throwable throwable0 = this.errs.terminate();
                if(throwable0 != h.TERMINATED) {
                    if(throwable0 == null) {
                        c0.onComplete();
                        return;
                    }
                    c0.onError(throwable0);
                }
                return;
            }
            if(v4 == 0) {
                v14 = v2;
                v13 = 0;
            }
            else {
                long v5 = this.lastId;
                int v6 = this.lastIndex;
                if(v4 <= v6 || arr_flowableFlatMap$InnerSubscriber[v6].id != v5) {
                    if(v4 <= v6) {
                        v6 = 0;
                    }
                    for(int v7 = 0; v7 < v4 && arr_flowableFlatMap$InnerSubscriber[v6].id != v5; ++v7) {
                        ++v6;
                        v6 = v6 == v4 ? 0 : v6 + 1;
                    }
                    this.lastIndex = v6;
                    this.lastId = arr_flowableFlatMap$InnerSubscriber[v6].id;
                }
                int v8 = v6;
                int v9 = 0;
                int v10 = 0;
            alab1:
                while(true) {
                    if(v10 < v4) {
                        if(this.checkTerminate()) {
                            return;
                        }
                        FlowableFlatMap.InnerSubscriber flowableFlatMap$InnerSubscriber0 = arr_flowableFlatMap$InnerSubscriber[v8];
                        Object object2 = null;
                        while(true) {
                            if(this.checkTerminate()) {
                                return;
                            }
                            C7.o o0 = flowableFlatMap$InnerSubscriber0.queue;
                            if(o0 == null) {
                                v11 = v4;
                                break;
                            }
                            v11 = v4;
                            Object object3 = object2;
                            long v12 = 0L;
                            while(v1 != 0L) {
                                try {
                                    object4 = o0.poll();
                                }
                                catch(Throwable throwable1) {
                                    io.reactivex.exceptions.c.throwIfFatal(throwable1);
                                    flowableFlatMap$InnerSubscriber0.dispose();
                                    this.errs.addThrowable(throwable1);
                                    if(!this.delayErrors) {
                                        this.upstream.cancel();
                                    }
                                    if(this.checkTerminate()) {
                                        return;
                                    }
                                    this.removeInner(flowableFlatMap$InnerSubscriber0);
                                    v9 = 1;
                                    v10 += 2;
                                    v4 = v11;
                                    continue alab1;
                                }
                                if(object4 == null) {
                                    object3 = null;
                                    break;
                                }
                                c0.onNext(object4);
                                if(this.checkTerminate()) {
                                    return;
                                }
                                --v1;
                                ++v12;
                                object3 = object4;
                            }
                            if(v12 != 0L) {
                                v1 = z ? 0x7FFFFFFFFFFFFFFFL : this.requested.addAndGet(-v12);
                                flowableFlatMap$InnerSubscriber0.requestMore(v12);
                            }
                            if(v1 == 0L || object3 == null) {
                                break;
                            }
                            v4 = v11;
                            object2 = object3;
                        }
                        if(flowableFlatMap$InnerSubscriber0.done && (flowableFlatMap$InnerSubscriber0.queue == null || flowableFlatMap$InnerSubscriber0.queue.isEmpty())) {
                            this.removeInner(flowableFlatMap$InnerSubscriber0);
                            if(this.checkTerminate()) {
                                return;
                            }
                            ++v2;
                            v9 = 1;
                        }
                        if(v1 == 0L) {
                            v13 = v9;
                            break;
                        }
                        else {
                            v8 = v8 + 1 == v11 ? 0 : v8 + 1;
                            ++v10;
                            v4 = v11;
                            continue;
                        }
                    }
                    v13 = v9;
                    break;
                }
                this.lastIndex = v8;
                this.lastId = arr_flowableFlatMap$InnerSubscriber[v8].id;
                v14 = v2;
            }
            if(v14 != 0L && !this.cancelled) {
                this.upstream.request(v14);
            }
            if(v13 == 0) {
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
        }
    }

    public C7.o getInnerQueue(FlowableFlatMap.InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        C7.o o0 = flowableFlatMap$InnerSubscriber0.queue;
        if(o0 == null) {
            o0 = new SpscArrayQueue(this.bufferSize);
            flowableFlatMap$InnerSubscriber0.queue = o0;
        }
        return o0;
    }

    public C7.o getMainQueue() {
        n n0 = this.queue;
        if(n0 == null) {
            n0 = this.maxConcurrency == 0x7FFFFFFF ? new b(this.bufferSize) : new SpscArrayQueue(this.maxConcurrency);
            this.queue = n0;
        }
        return n0;
    }

    public void innerError(FlowableFlatMap.InnerSubscriber flowableFlatMap$InnerSubscriber0, Throwable throwable0) {
        if(this.errs.addThrowable(throwable0)) {
            flowableFlatMap$InnerSubscriber0.done = true;
            if(!this.delayErrors) {
                this.upstream.cancel();
                FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (FlowableFlatMap.InnerSubscriber[])this.subscribers.getAndSet(FlowableFlatMap.MergeSubscriber.CANCELLED);
                for(int v = 0; v < arr_flowableFlatMap$InnerSubscriber.length; ++v) {
                    arr_flowableFlatMap$InnerSubscriber[v].dispose();
                }
            }
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        if(this.errs.addThrowable(throwable0)) {
            this.done = true;
            if(!this.delayErrors) {
                FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (FlowableFlatMap.InnerSubscriber[])this.subscribers.getAndSet(FlowableFlatMap.MergeSubscriber.CANCELLED);
                for(int v = 0; v < arr_flowableFlatMap$InnerSubscriber.length; ++v) {
                    arr_flowableFlatMap$InnerSubscriber[v].dispose();
                }
            }
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        Object object1;
        oe.b b0;
        if(this.done) {
            return;
        }
        try {
            b0 = (oe.b)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null Publisher");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            this.upstream.cancel();
            this.onError(throwable0);
            return;
        }
        if(b0 instanceof Callable) {
            try {
                object1 = ((Callable)b0).call();
            }
            catch(Throwable throwable1) {
                io.reactivex.exceptions.c.throwIfFatal(throwable1);
                this.errs.addThrowable(throwable1);
                this.drain();
                return;
            }
            if(object1 != null) {
                this.tryEmitScalar(object1);
                return;
            }
            if(this.maxConcurrency != 0x7FFFFFFF && !this.cancelled) {
                int v = this.scalarEmitted + 1;
                this.scalarEmitted = v;
                int v1 = this.scalarLimit;
                if(v == v1) {
                    this.scalarEmitted = 0;
                    this.upstream.request(((long)v1));
                }
            }
        }
        else {
            long v2 = this.uniqueId;
            this.uniqueId = v2 + 1L;
            FlowableFlatMap.InnerSubscriber flowableFlatMap$InnerSubscriber0 = new FlowableFlatMap.InnerSubscriber(this, v2);
            if(this.addInner(flowableFlatMap$InnerSubscriber0)) {
                b0.subscribe(flowableFlatMap$InnerSubscriber0);
            }
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            if(!this.cancelled) {
                int v = this.maxConcurrency;
                if(v == 0x7FFFFFFF) {
                    d0.request(0x7FFFFFFFFFFFFFFFL);
                    return;
                }
                d0.request(((long)v));
            }
        }
    }

    public void removeInner(FlowableFlatMap.InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber1;
        while(true) {
            FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber = (FlowableFlatMap.InnerSubscriber[])this.subscribers.get();
            int v = arr_flowableFlatMap$InnerSubscriber.length;
            if(v == 0) {
                return;
            }
            int v1 = 0;
            while(true) {
                if(v1 < v) {
                    if(arr_flowableFlatMap$InnerSubscriber[v1] == flowableFlatMap$InnerSubscriber0) {
                        break;
                    }
                    else {
                        ++v1;
                        continue;
                    }
                }
                v1 = -1;
                break;
            }
            if(v1 < 0) {
                return;
            }
            if(v == 1) {
                arr_flowableFlatMap$InnerSubscriber1 = FlowableFlatMap.MergeSubscriber.EMPTY;
            }
            else {
                FlowableFlatMap.InnerSubscriber[] arr_flowableFlatMap$InnerSubscriber2 = new FlowableFlatMap.InnerSubscriber[v - 1];
                System.arraycopy(arr_flowableFlatMap$InnerSubscriber, 0, arr_flowableFlatMap$InnerSubscriber2, 0, v1);
                System.arraycopy(arr_flowableFlatMap$InnerSubscriber, v1 + 1, arr_flowableFlatMap$InnerSubscriber2, v1, v - v1 - 1);
                arr_flowableFlatMap$InnerSubscriber1 = arr_flowableFlatMap$InnerSubscriber2;
            }
            AtomicReference atomicReference0 = this.subscribers;
            do {
                if(atomicReference0.compareAndSet(arr_flowableFlatMap$InnerSubscriber, arr_flowableFlatMap$InnerSubscriber1)) {
                    return;
                }
            }
            while(atomicReference0.get() == arr_flowableFlatMap$InnerSubscriber);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.drain();
        }
    }

    public void tryEmit(Object object0, FlowableFlatMap.InnerSubscriber flowableFlatMap$InnerSubscriber0) {
        if(this.get() != 0 || !this.compareAndSet(0, 1)) {
            C7.o o1 = flowableFlatMap$InnerSubscriber0.queue;
            if(o1 == null) {
                o1 = new SpscArrayQueue(this.bufferSize);
                flowableFlatMap$InnerSubscriber0.queue = o1;
            }
            if(!o1.offer(object0)) {
                this.onError(new MissingBackpressureException("Inner queue full?!"));
                return;
            }
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        else {
            long v = this.requested.get();
            C7.o o0 = flowableFlatMap$InnerSubscriber0.queue;
            if(v == 0L || o0 != null && !o0.isEmpty()) {
                if(o0 == null) {
                    o0 = this.getInnerQueue(flowableFlatMap$InnerSubscriber0);
                }
                if(!o0.offer(object0)) {
                    this.onError(new MissingBackpressureException("Inner queue full?!"));
                    return;
                }
            }
            else {
                this.downstream.onNext(object0);
                if(v != 0x7FFFFFFFFFFFFFFFL) {
                    this.requested.decrementAndGet();
                }
                flowableFlatMap$InnerSubscriber0.requestMore(1L);
            }
            if(this.decrementAndGet() == 0) {
                return;
            }
        }
        this.drainLoop();
    }

    public void tryEmitScalar(Object object0) {
        if(this.get() != 0 || !this.compareAndSet(0, 1)) {
            if(!this.getMainQueue().offer(object0)) {
                this.onError(new IllegalStateException("Scalar queue full?!"));
                return;
            }
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        else {
            long v = this.requested.get();
            C7.o o0 = this.queue;
            if(v == 0L || o0 != null && !o0.isEmpty()) {
                if(o0 == null) {
                    o0 = this.getMainQueue();
                }
                if(!o0.offer(object0)) {
                    this.onError(new IllegalStateException("Scalar queue full?!"));
                    return;
                }
            }
            else {
                this.downstream.onNext(object0);
                if(v != 0x7FFFFFFFFFFFFFFFL) {
                    this.requested.decrementAndGet();
                }
                if(this.maxConcurrency != 0x7FFFFFFF && !this.cancelled) {
                    int v1 = this.scalarEmitted + 1;
                    this.scalarEmitted = v1;
                    int v2 = this.scalarLimit;
                    if(v1 == v2) {
                        this.scalarEmitted = 0;
                        this.upstream.request(((long)v2));
                    }
                }
            }
            if(this.decrementAndGet() == 0) {
                return;
            }
        }
        this.drainLoop();
    }
}

