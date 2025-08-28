package io.reactivex.internal.operators.flowable;

import A7.a;
import io.reactivex.BackpressureOverflowStrategy;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.o;

final class FlowableOnBackpressureBufferStrategy.OnBackpressureBufferStrategySubscriber extends AtomicInteger implements d, o {
    final long bufferSize;
    volatile boolean cancelled;
    final Deque deque;
    volatile boolean done;
    final c downstream;
    Throwable error;
    final a onOverflow;
    final AtomicLong requested;
    private static final long serialVersionUID = 3240706908776709697L;
    final BackpressureOverflowStrategy strategy;
    d upstream;

    public FlowableOnBackpressureBufferStrategy.OnBackpressureBufferStrategySubscriber(c c0, a a0, BackpressureOverflowStrategy backpressureOverflowStrategy0, long v) {
        super();
        this.downstream = c0;
        this.onOverflow = a0;
        this.strategy = backpressureOverflowStrategy0;
        this.bufferSize = v;
        this.requested = new AtomicLong();
        this.deque = new ArrayDeque();
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        this.upstream.cancel();
        if(this.getAndIncrement() == 0) {
            this.clear(this.deque);
        }
    }

    public void clear(Deque deque0) {
        __monitor_enter(deque0);
        try {
            deque0.clear();
        }
        catch(Throwable throwable0) {
            __monitor_exit(deque0);
            throw throwable0;
        }
        __monitor_exit(deque0);
    }

    public void drain() {
        Object object0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        Deque deque0 = this.deque;
        c c0 = this.downstream;
        int v = 1;
        do {
            long v1 = this.requested.get();
            long v2 = 0L;
            int v3;
            while((v3 = Long.compare(v2, v1)) != 0) {
                if(this.cancelled) {
                    this.clear(deque0);
                    return;
                }
                boolean z = this.done;
                __monitor_enter(deque0);
                try {
                    object0 = deque0.poll();
                }
                catch(Throwable throwable0) {
                    __monitor_exit(deque0);
                    throw throwable0;
                }
                __monitor_exit(deque0);
                if(z) {
                    Throwable throwable1 = this.error;
                    if(throwable1 != null) {
                        this.clear(deque0);
                        c0.onError(throwable1);
                        return;
                    }
                    if(object0 == null) {
                        c0.onComplete();
                        return;
                    }
                }
                if(object0 == null) {
                    break;
                }
                c0.onNext(object0);
                ++v2;
            }
            if(v3 == 0) {
                if(this.cancelled) {
                    this.clear(deque0);
                    return;
                }
                boolean z1 = this.done;
                __monitor_enter(deque0);
                try {
                    boolean z2 = deque0.isEmpty();
                }
                catch(Throwable throwable2) {
                    __monitor_exit(deque0);
                    throw throwable2;
                }
                __monitor_exit(deque0);
                if(z1) {
                    Throwable throwable3 = this.error;
                    if(throwable3 != null) {
                        this.clear(deque0);
                        c0.onError(throwable3);
                        return;
                    }
                    if(z2) {
                        c0.onComplete();
                        return;
                    }
                }
            }
            if(v2 != 0L) {
                io.reactivex.internal.util.c.produced(this.requested, v2);
            }
            v = this.addAndGet(-v);
        }
        while(v != 0);
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            F7.a.onError(throwable0);
            return;
        }
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        boolean z1;
        if(this.done) {
            return;
        }
        boolean z = false;
        Deque deque0 = this.deque;
        __monitor_enter(deque0);
        try {
            if(Long.compare(deque0.size(), this.bufferSize) == 0) {
                z1 = true;
                switch(d2.a[this.strategy.ordinal()]) {
                    case 1: {
                        deque0.pollLast();
                        deque0.offer(object0);
                        break;
                    }
                    case 2: {
                        deque0.poll();
                        deque0.offer(object0);
                        break;
                    }
                    default: {
                        goto label_23;
                    }
                }
                z1 = false;
                z = true;
            }
            else {
                deque0.offer(object0);
                z1 = false;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(deque0);
            throw throwable0;
        }
    label_23:
        __monitor_exit(deque0);
        if(z) {
            a a0 = this.onOverflow;
            if(a0 != null) {
                try {
                    a0.run();
                }
                catch(Throwable throwable1) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable1);
                    this.upstream.cancel();
                    this.onError(throwable1);
                }
            }
        }
        else {
            if(z1) {
                this.upstream.cancel();
                this.onError(new MissingBackpressureException());
                return;
            }
            this.drain();
        }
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

