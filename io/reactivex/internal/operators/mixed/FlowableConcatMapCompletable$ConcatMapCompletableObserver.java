package io.reactivex.internal.operators.mixed;

import C7.n;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;
import v7.o;

final class FlowableConcatMapCompletable.ConcatMapCompletableObserver extends AtomicInteger implements b, o {
    static final class ConcatMapInnerObserver extends AtomicReference implements d {
        final FlowableConcatMapCompletable.ConcatMapCompletableObserver parent;
        private static final long serialVersionUID = 0x4E3F736D9160236FL;

        public ConcatMapInnerObserver(FlowableConcatMapCompletable.ConcatMapCompletableObserver flowableConcatMapCompletable$ConcatMapCompletableObserver0) {
            super();
            this.parent = flowableConcatMapCompletable$ConcatMapCompletableObserver0;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // v7.d
        public void onComplete() {
            this.parent.innerComplete();
        }

        @Override  // v7.d
        public void onError(Throwable throwable0) {
            this.parent.innerError(throwable0);
        }

        @Override  // v7.d
        public void onSubscribe(b b0) {
            DisposableHelper.replace(this, b0);
        }
    }

    volatile boolean active;
    int consumed;
    volatile boolean disposed;
    volatile boolean done;
    final d downstream;
    final ErrorMode errorMode;
    final AtomicThrowable errors;
    final ConcatMapInnerObserver inner;
    final A7.o mapper;
    final int prefetch;
    final n queue;
    private static final long serialVersionUID = 3610901111000061034L;
    oe.d upstream;

    public FlowableConcatMapCompletable.ConcatMapCompletableObserver(d d0, A7.o o0, ErrorMode errorMode0, int v) {
        super();
        this.downstream = d0;
        this.mapper = o0;
        this.errorMode = errorMode0;
        this.prefetch = v;
        this.errors = new AtomicThrowable();
        this.inner = new ConcatMapInnerObserver(this);
        this.queue = new SpscArrayQueue(v);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.disposed = true;
        this.upstream.cancel();
        this.inner.dispose();
        if(this.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        g g0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        do {
            if(this.disposed) {
                this.queue.clear();
                return;
            }
            if(!this.active) {
                if(this.errorMode == ErrorMode.BOUNDARY && this.errors.get() != null) {
                    this.queue.clear();
                    Throwable throwable0 = this.errors.terminate();
                    this.downstream.onError(throwable0);
                    return;
                }
                boolean z = this.done;
                Object object0 = this.queue.poll();
                if(z && object0 == null) {
                    Throwable throwable1 = this.errors.terminate();
                    if(throwable1 != null) {
                        this.downstream.onError(throwable1);
                        return;
                    }
                    this.downstream.onComplete();
                    return;
                }
                if(object0 != null) {
                    int v = this.prefetch - (this.prefetch >> 1);
                    int v1 = this.consumed + 1;
                    if(v1 == v) {
                        this.consumed = 0;
                        this.upstream.request(((long)v));
                    }
                    else {
                        this.consumed = v1;
                    }
                    try {
                        g0 = (g)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null CompletableSource");
                    }
                    catch(Throwable throwable2) {
                        c.throwIfFatal(throwable2);
                        this.queue.clear();
                        this.upstream.cancel();
                        this.errors.addThrowable(throwable2);
                        Throwable throwable3 = this.errors.terminate();
                        this.downstream.onError(throwable3);
                        return;
                    }
                    this.active = true;
                    g0.subscribe(this.inner);
                }
            }
        }
        while(this.decrementAndGet() != 0);
    }

    public void innerComplete() {
        this.active = false;
        this.drain();
    }

    public void innerError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            if(this.errorMode != ErrorMode.IMMEDIATE) {
                this.active = false;
                this.drain();
                return;
            }
            this.upstream.cancel();
            Throwable throwable1 = this.errors.terminate();
            if(throwable1 != h.TERMINATED) {
                this.downstream.onError(throwable1);
            }
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
        else {
            a.onError(throwable0);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.disposed;
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            if(this.errorMode != ErrorMode.IMMEDIATE) {
                this.done = true;
                this.drain();
                return;
            }
            this.inner.dispose();
            Throwable throwable1 = this.errors.terminate();
            if(throwable1 != h.TERMINATED) {
                this.downstream.onError(throwable1);
            }
            if(this.getAndIncrement() == 0) {
                this.queue.clear();
            }
        }
        else {
            a.onError(throwable0);
        }
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.queue.offer(object0)) {
            this.drain();
            return;
        }
        this.upstream.cancel();
        this.onError(new MissingBackpressureException("Queue full?!"));
    }

    @Override  // v7.o
    public void onSubscribe(oe.d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(((long)this.prefetch));
        }
    }
}

