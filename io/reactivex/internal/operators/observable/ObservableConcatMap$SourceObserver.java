package io.reactivex.internal.operators.observable;

import A7.o;
import C7.j;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

final class ObservableConcatMap.SourceObserver extends AtomicInteger implements b, H {
    static final class InnerObserver extends AtomicReference implements H {
        final H downstream;
        final ObservableConcatMap.SourceObserver parent;
        private static final long serialVersionUID = 0x989F8DABFE7FF127L;

        public InnerObserver(H h0, ObservableConcatMap.SourceObserver observableConcatMap$SourceObserver0) {
            super();
            this.downstream = h0;
            this.parent = observableConcatMap$SourceObserver0;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // v7.H
        public void onComplete() {
            this.parent.innerComplete();
        }

        @Override  // v7.H
        public void onError(Throwable throwable0) {
            this.parent.dispose();
            this.downstream.onError(throwable0);
        }

        @Override  // v7.H
        public void onNext(Object object0) {
            this.downstream.onNext(object0);
        }

        @Override  // v7.H
        public void onSubscribe(b b0) {
            DisposableHelper.replace(this, b0);
        }
    }

    volatile boolean active;
    final int bufferSize;
    volatile boolean disposed;
    volatile boolean done;
    final H downstream;
    int fusionMode;
    final InnerObserver inner;
    final o mapper;
    C7.o queue;
    private static final long serialVersionUID = 0x7A85719C209CA572L;
    b upstream;

    public ObservableConcatMap.SourceObserver(H h0, o o0, int v) {
        super();
        this.downstream = h0;
        this.mapper = o0;
        this.bufferSize = v;
        this.inner = new InnerObserver(h0, this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.disposed = true;
        this.inner.dispose();
        this.upstream.dispose();
        if(this.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        F f0;
        Object object0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        do {
            if(this.disposed) {
                this.queue.clear();
                return;
            }
            if(!this.active) {
                try {
                    boolean z = this.done;
                    object0 = this.queue.poll();
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.dispose();
                    this.queue.clear();
                    this.downstream.onError(throwable0);
                    return;
                }
                if(z && object0 == null) {
                    this.disposed = true;
                    this.downstream.onComplete();
                    return;
                }
                if(object0 != null) {
                    try {
                        f0 = (F)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null ObservableSource");
                    }
                    catch(Throwable throwable1) {
                        c.throwIfFatal(throwable1);
                        this.dispose();
                        this.queue.clear();
                        this.downstream.onError(throwable1);
                        return;
                    }
                    this.active = true;
                    f0.subscribe(this.inner);
                }
            }
        }
        while(this.decrementAndGet() != 0);
    }

    public void innerComplete() {
        this.active = false;
        this.drain();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.disposed;
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.dispose();
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        if(this.fusionMode == 0) {
            this.queue.offer(object0);
        }
        this.drain();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            if(b0 instanceof j) {
                int v = ((j)b0).requestFusion(3);
                if(v == 1) {
                    this.fusionMode = 1;
                    this.queue = (j)b0;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    this.drain();
                    return;
                }
                if(v == 2) {
                    this.fusionMode = 2;
                    this.queue = (j)b0;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new io.reactivex.internal.queue.b(this.bufferSize);
            this.downstream.onSubscribe(this);
        }
    }
}

