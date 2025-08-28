package io.reactivex.internal.operators.completable;

import C7.l;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.SpscArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;
import v7.j;
import v7.o;

final class CompletableConcat.CompletableConcatSubscriber extends AtomicInteger implements b, o {
    static final class ConcatInnerObserver extends AtomicReference implements d {
        final CompletableConcat.CompletableConcatSubscriber parent;
        private static final long serialVersionUID = 0xB44CACFA3F64B7F1L;

        public ConcatInnerObserver(CompletableConcat.CompletableConcatSubscriber completableConcat$CompletableConcatSubscriber0) {
            super();
            this.parent = completableConcat$CompletableConcatSubscriber0;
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
    volatile boolean done;
    final d downstream;
    final ConcatInnerObserver inner;
    final int limit;
    final AtomicBoolean once;
    final int prefetch;
    C7.o queue;
    private static final long serialVersionUID = 0x7D58C452A57FAA4CL;
    int sourceFused;
    oe.d upstream;

    public CompletableConcat.CompletableConcatSubscriber(d d0, int v) {
        super();
        this.downstream = d0;
        this.prefetch = v;
        this.inner = new ConcatInnerObserver(this);
        this.once = new AtomicBoolean();
        this.limit = v - (v >> 2);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.cancel();
        DisposableHelper.dispose(this.inner);
    }

    public void drain() {
        g g0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        do {
            if(this.isDisposed()) {
                return;
            }
            if(!this.active) {
                try {
                    boolean z = this.done;
                    g0 = (g)this.queue.poll();
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.innerError(throwable0);
                    return;
                }
                if(z && g0 == null) {
                    if(this.once.compareAndSet(false, true)) {
                        this.downstream.onComplete();
                    }
                    return;
                }
                if(g0 != null) {
                    this.active = true;
                    g0.subscribe(this.inner);
                    this.request();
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
        if(this.once.compareAndSet(false, true)) {
            this.upstream.cancel();
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.inner.get()));
    }

    @Override  // v7.o
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.once.compareAndSet(false, true)) {
            DisposableHelper.dispose(this.inner);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.onNext(((g)object0));
    }

    public void onNext(g g0) {
        if(this.sourceFused == 0 && !this.queue.offer(g0)) {
            this.onError(new MissingBackpressureException());
            return;
        }
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(oe.d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            long v = this.prefetch == 0x7FFFFFFF ? 0x7FFFFFFFFFFFFFFFL : ((long)this.prefetch);
            if(d0 instanceof l) {
                int v1 = ((l)d0).requestFusion(3);
                if(v1 == 1) {
                    this.sourceFused = 1;
                    this.queue = (l)d0;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    this.drain();
                    return;
                }
                if(v1 == 2) {
                    this.sourceFused = 2;
                    this.queue = (l)d0;
                    this.downstream.onSubscribe(this);
                    d0.request(v);
                    return;
                }
            }
            this.queue = this.prefetch == 0x7FFFFFFF ? new io.reactivex.internal.queue.b(j.bufferSize()) : new SpscArrayQueue(this.prefetch);
            this.downstream.onSubscribe(this);
            d0.request(v);
        }
    }

    public void request() {
        if(this.sourceFused != 1) {
            int v = this.consumed + 1;
            if(v == this.limit) {
                this.consumed = 0;
                this.upstream.request(((long)v));
                return;
            }
            this.consumed = v;
        }
    }
}

