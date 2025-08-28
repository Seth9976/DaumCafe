package io.reactivex.internal.operators.flowable;

import C7.n;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.j;
import v7.o;
import v7.t;

final class FlowableMergeWithMaybe.MergeWithObserver extends AtomicInteger implements d, o {
    static final class OtherObserver extends AtomicReference implements t {
        final FlowableMergeWithMaybe.MergeWithObserver parent;
        private static final long serialVersionUID = -2935427570954647017L;

        public OtherObserver(FlowableMergeWithMaybe.MergeWithObserver flowableMergeWithMaybe$MergeWithObserver0) {
            super();
            this.parent = flowableMergeWithMaybe$MergeWithObserver0;
        }

        @Override  // v7.t
        public void onComplete() {
            this.parent.otherComplete();
        }

        @Override  // v7.t
        public void onError(Throwable throwable0) {
            this.parent.otherError(throwable0);
        }

        @Override  // v7.t
        public void onSubscribe(b b0) {
            DisposableHelper.setOnce(this, b0);
        }

        @Override  // v7.t
        public void onSuccess(Object object0) {
            this.parent.otherSuccess(object0);
        }
    }

    static final int OTHER_STATE_CONSUMED_OR_EMPTY = 2;
    static final int OTHER_STATE_HAS_VALUE = 1;
    volatile boolean cancelled;
    int consumed;
    final c downstream;
    long emitted;
    final AtomicThrowable error;
    final int limit;
    volatile boolean mainDone;
    final AtomicReference mainSubscription;
    final OtherObserver otherObserver;
    volatile int otherState;
    final int prefetch;
    volatile n queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0xC042756724718909L;
    Object singleItem;

    public FlowableMergeWithMaybe.MergeWithObserver(c c0) {
        super();
        this.downstream = c0;
        this.mainSubscription = new AtomicReference();
        this.otherObserver = new OtherObserver(this);
        this.error = new AtomicThrowable();
        this.requested = new AtomicLong();
        int v = j.bufferSize();
        this.prefetch = v;
        this.limit = v - (v >> 2);
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelled = true;
        SubscriptionHelper.cancel(this.mainSubscription);
        DisposableHelper.dispose(this.otherObserver);
        if(this.getAndIncrement() == 0) {
            this.queue = null;
            this.singleItem = null;
        }
    }

    public void drain() {
        if(this.getAndIncrement() == 0) {
            this.drainLoop();
        }
    }

    public void drainLoop() {
        c c0 = this.downstream;
        long v = this.emitted;
        int v1 = this.consumed;
        int v2 = this.limit;
        int v3 = 1;
        do {
            long v4 = this.requested.get();
            int v5;
            while((v5 = Long.compare(v, v4)) != 0) {
                if(this.cancelled) {
                    this.singleItem = null;
                    this.queue = null;
                    return;
                }
                if(this.error.get() != null) {
                    this.singleItem = null;
                    this.queue = null;
                    c0.onError(this.error.terminate());
                    return;
                }
                int v6 = this.otherState;
                if(v6 == 1) {
                    Object object0 = this.singleItem;
                    this.singleItem = null;
                    this.otherState = 2;
                    c0.onNext(object0);
                    ++v;
                }
                else {
                    boolean z = this.mainDone;
                    Object object1 = this.queue == null ? null : this.queue.poll();
                    if(z && object1 == null && v6 == 2) {
                        this.queue = null;
                        c0.onComplete();
                        return;
                    }
                    if(object1 == null) {
                        break;
                    }
                    c0.onNext(object1);
                    ++v;
                    if(v1 + 1 == v2) {
                        ((d)this.mainSubscription.get()).request(((long)v2));
                        v1 = 0;
                    }
                    else {
                        ++v1;
                    }
                }
            }
            if(v5 == 0) {
                if(this.cancelled) {
                    this.singleItem = null;
                    this.queue = null;
                    return;
                }
                if(this.error.get() != null) {
                    this.singleItem = null;
                    this.queue = null;
                    c0.onError(this.error.terminate());
                    return;
                }
                if(this.mainDone && (this.queue == null || this.queue.isEmpty()) && this.otherState == 2) {
                    this.queue = null;
                    c0.onComplete();
                    return;
                }
            }
            this.emitted = v;
            this.consumed = v1;
            v3 = this.addAndGet(-v3);
        }
        while(v3 != 0);
    }

    public n getOrCreateQueue() {
        n n0 = this.queue;
        if(n0 == null) {
            n0 = new SpscArrayQueue(j.bufferSize());
            this.queue = n0;
        }
        return n0;
    }

    @Override  // v7.o
    public void onComplete() {
        this.mainDone = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.error.addThrowable(throwable0)) {
            DisposableHelper.dispose(this.otherObserver);
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.compareAndSet(0, 1)) {
            long v = this.emitted;
            if(this.requested.get() == v) {
                this.getOrCreateQueue().offer(object0);
            }
            else {
                n n0 = this.queue;
                if(n0 == null || n0.isEmpty()) {
                    this.emitted = v + 1L;
                    this.downstream.onNext(object0);
                    int v1 = this.consumed + 1;
                    if(v1 == this.limit) {
                        this.consumed = 0;
                        ((d)this.mainSubscription.get()).request(((long)v1));
                    }
                    else {
                        this.consumed = v1;
                    }
                }
                else {
                    n0.offer(object0);
                }
            }
            if(this.decrementAndGet() == 0) {
                return;
            }
        }
        else {
            this.getOrCreateQueue().offer(object0);
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        this.drainLoop();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this.mainSubscription, d0, ((long)this.prefetch));
    }

    public void otherComplete() {
        this.otherState = 2;
        this.drain();
    }

    public void otherError(Throwable throwable0) {
        if(this.error.addThrowable(throwable0)) {
            SubscriptionHelper.cancel(this.mainSubscription);
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    public void otherSuccess(Object object0) {
        if(this.compareAndSet(0, 1)) {
            long v = this.emitted;
            if(this.requested.get() == v) {
                this.singleItem = object0;
                this.otherState = 1;
                if(this.decrementAndGet() == 0) {
                    return;
                }
            }
            else {
                this.emitted = v + 1L;
                this.downstream.onNext(object0);
                this.otherState = 2;
            }
        }
        else {
            this.singleItem = object0;
            this.otherState = 1;
            if(this.getAndIncrement() != 0) {
                return;
            }
        }
        this.drainLoop();
    }

    @Override  // oe.d
    public void request(long v) {
        io.reactivex.internal.util.c.add(this.requested, v);
        this.drain();
    }
}

