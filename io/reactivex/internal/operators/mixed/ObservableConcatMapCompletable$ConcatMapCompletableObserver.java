package io.reactivex.internal.operators.mixed;

import A7.o;
import C7.j;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.internal.util.h;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.d;
import v7.g;

final class ObservableConcatMapCompletable.ConcatMapCompletableObserver extends AtomicInteger implements b, H {
    static final class ConcatMapInnerObserver extends AtomicReference implements d {
        final ObservableConcatMapCompletable.ConcatMapCompletableObserver parent;
        private static final long serialVersionUID = 0x4E3F736D9160236FL;

        public ConcatMapInnerObserver(ObservableConcatMapCompletable.ConcatMapCompletableObserver observableConcatMapCompletable$ConcatMapCompletableObserver0) {
            super();
            this.parent = observableConcatMapCompletable$ConcatMapCompletableObserver0;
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
    volatile boolean disposed;
    volatile boolean done;
    final d downstream;
    final ErrorMode errorMode;
    final AtomicThrowable errors;
    final ConcatMapInnerObserver inner;
    final o mapper;
    final int prefetch;
    C7.o queue;
    private static final long serialVersionUID = 3610901111000061034L;
    b upstream;

    public ObservableConcatMapCompletable.ConcatMapCompletableObserver(d d0, o o0, ErrorMode errorMode0, int v) {
        super();
        this.downstream = d0;
        this.mapper = o0;
        this.errorMode = errorMode0;
        this.prefetch = v;
        this.errors = new AtomicThrowable();
        this.inner = new ConcatMapInnerObserver(this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.disposed = true;
        this.upstream.dispose();
        this.inner.dispose();
        if(this.getAndIncrement() == 0) {
            this.queue.clear();
        }
    }

    public void drain() {
        boolean z1;
        g g0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        AtomicThrowable atomicThrowable0 = this.errors;
        ErrorMode errorMode0 = this.errorMode;
        do {
            if(this.disposed) {
                this.queue.clear();
                return;
            }
            if(!this.active) {
                if(errorMode0 == ErrorMode.BOUNDARY && atomicThrowable0.get() != null) {
                    this.disposed = true;
                    this.queue.clear();
                    Throwable throwable0 = atomicThrowable0.terminate();
                    this.downstream.onError(throwable0);
                    return;
                }
                try {
                    boolean z = this.done;
                    Object object0 = this.queue.poll();
                    if(object0 == null) {
                        g0 = null;
                        z1 = true;
                    }
                    else {
                        g0 = (g)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null CompletableSource");
                        z1 = false;
                    }
                }
                catch(Throwable throwable1) {
                    c.throwIfFatal(throwable1);
                    this.disposed = true;
                    this.queue.clear();
                    this.upstream.dispose();
                    atomicThrowable0.addThrowable(throwable1);
                    Throwable throwable2 = atomicThrowable0.terminate();
                    this.downstream.onError(throwable2);
                    return;
                }
                if(z && z1) {
                    this.disposed = true;
                    Throwable throwable3 = atomicThrowable0.terminate();
                    if(throwable3 != null) {
                        this.downstream.onError(throwable3);
                        return;
                    }
                    this.downstream.onComplete();
                    return;
                }
                if(!z1) {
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
            this.disposed = true;
            this.upstream.dispose();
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

    @Override  // v7.H
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.errors.addThrowable(throwable0)) {
            if(this.errorMode != ErrorMode.IMMEDIATE) {
                this.done = true;
                this.drain();
                return;
            }
            this.disposed = true;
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

    @Override  // v7.H
    public void onNext(Object object0) {
        if(object0 != null) {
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
                    this.queue = (j)b0;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    this.drain();
                    return;
                }
                if(v == 2) {
                    this.queue = (j)b0;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new io.reactivex.internal.queue.b(this.prefetch);
            this.downstream.onSubscribe(this);
        }
    }
}

