package io.reactivex.internal.operators.observable;

import A7.o;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.observers.InnerQueuedObserver;
import io.reactivex.internal.observers.j;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ErrorMode;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

final class ObservableConcatMapEager.ConcatMapEagerMainObserver extends AtomicInteger implements b, j, H {
    int activeCount;
    volatile boolean cancelled;
    InnerQueuedObserver current;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable error;
    final ErrorMode errorMode;
    final o mapper;
    final int maxConcurrency;
    final ArrayDeque observers;
    final int prefetch;
    C7.o queue;
    private static final long serialVersionUID = 0x7023F1BCC236905EL;
    int sourceMode;
    b upstream;

    public ObservableConcatMapEager.ConcatMapEagerMainObserver(H h0, o o0, int v, int v1, ErrorMode errorMode0) {
        super();
        this.downstream = h0;
        this.mapper = o0;
        this.maxConcurrency = v;
        this.prefetch = v1;
        this.errorMode = errorMode0;
        this.error = new AtomicThrowable();
        this.observers = new ArrayDeque();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.cancelled) {
            return;
        }
        this.cancelled = true;
        this.upstream.dispose();
        this.drainAndDispose();
    }

    public void disposeAll() {
        InnerQueuedObserver innerQueuedObserver0 = this.current;
        if(innerQueuedObserver0 != null) {
            innerQueuedObserver0.dispose();
        }
        InnerQueuedObserver innerQueuedObserver1;
        while((innerQueuedObserver1 = (InnerQueuedObserver)this.observers.poll()) != null) {
            innerQueuedObserver1.dispose();
        }
    }

    @Override  // io.reactivex.internal.observers.j
    public void drain() {
        Object object1;
        F f0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        C7.o o0 = this.queue;
        ArrayDeque arrayDeque0 = this.observers;
        H h0 = this.downstream;
        ErrorMode errorMode0 = this.errorMode;
        int v = 1;
    alab1:
        while(true) {
            int v1;
            for(v1 = this.activeCount; v1 != this.maxConcurrency; ++v1) {
                if(this.cancelled) {
                    o0.clear();
                    this.disposeAll();
                    return;
                }
                if(errorMode0 == ErrorMode.IMMEDIATE && ((Throwable)this.error.get()) != null) {
                    o0.clear();
                    this.disposeAll();
                    h0.onError(this.error.terminate());
                    return;
                }
                try {
                    Object object0 = o0.poll();
                    if(object0 == null) {
                        break;
                    }
                    f0 = (F)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null ObservableSource");
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.upstream.dispose();
                    o0.clear();
                    this.disposeAll();
                    this.error.addThrowable(throwable0);
                    h0.onError(this.error.terminate());
                    return;
                }
                InnerQueuedObserver innerQueuedObserver0 = new InnerQueuedObserver(this, this.prefetch);
                arrayDeque0.offer(innerQueuedObserver0);
                f0.subscribe(innerQueuedObserver0);
            }
            this.activeCount = v1;
            if(this.cancelled) {
                o0.clear();
                this.disposeAll();
                return;
            }
            if(errorMode0 == ErrorMode.IMMEDIATE && ((Throwable)this.error.get()) != null) {
                o0.clear();
                this.disposeAll();
                h0.onError(this.error.terminate());
                return;
            }
            InnerQueuedObserver innerQueuedObserver1 = this.current;
            if(innerQueuedObserver1 == null) {
                if(errorMode0 == ErrorMode.BOUNDARY && ((Throwable)this.error.get()) != null) {
                    o0.clear();
                    this.disposeAll();
                    h0.onError(this.error.terminate());
                    return;
                }
                boolean z = this.done;
                InnerQueuedObserver innerQueuedObserver2 = (InnerQueuedObserver)arrayDeque0.poll();
                if(z && innerQueuedObserver2 == null) {
                    if(((Throwable)this.error.get()) != null) {
                        o0.clear();
                        this.disposeAll();
                        h0.onError(this.error.terminate());
                        return;
                    }
                    h0.onComplete();
                    return;
                }
                if(innerQueuedObserver2 != null) {
                    this.current = innerQueuedObserver2;
                }
                innerQueuedObserver1 = innerQueuedObserver2;
            }
            if(innerQueuedObserver1 != null) {
                C7.o o1 = innerQueuedObserver1.queue();
                while(true) {
                    if(this.cancelled) {
                        o0.clear();
                        this.disposeAll();
                        return;
                    }
                    boolean z1 = innerQueuedObserver1.isDone();
                    if(errorMode0 == ErrorMode.IMMEDIATE && ((Throwable)this.error.get()) != null) {
                        o0.clear();
                        this.disposeAll();
                        h0.onError(this.error.terminate());
                        return;
                    }
                    try {
                        object1 = o1.poll();
                    }
                    catch(Throwable throwable1) {
                        c.throwIfFatal(throwable1);
                        this.error.addThrowable(throwable1);
                        this.current = null;
                        --this.activeCount;
                        continue alab1;
                    }
                    if(z1 && object1 == null) {
                        this.current = null;
                        --this.activeCount;
                        continue alab1;
                    }
                    if(object1 == null) {
                        break;
                    }
                    h0.onNext(object1);
                }
            }
            v = this.addAndGet(-v);
            if(v == 0) {
                break;
            }
        }
    }

    public void drainAndDispose() {
        if(this.getAndIncrement() == 0) {
            while(true) {
                this.queue.clear();
                this.disposeAll();
                if(this.decrementAndGet() == 0) {
                    break;
                }
            }
        }
    }

    @Override  // io.reactivex.internal.observers.j
    public void innerComplete(InnerQueuedObserver innerQueuedObserver0) {
        innerQueuedObserver0.setDone();
        this.drain();
    }

    @Override  // io.reactivex.internal.observers.j
    public void innerError(InnerQueuedObserver innerQueuedObserver0, Throwable throwable0) {
        if(this.error.addThrowable(throwable0)) {
            if(this.errorMode == ErrorMode.IMMEDIATE) {
                this.upstream.dispose();
            }
            innerQueuedObserver0.setDone();
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // io.reactivex.internal.observers.j
    public void innerNext(InnerQueuedObserver innerQueuedObserver0, Object object0) {
        innerQueuedObserver0.queue().offer(object0);
        this.drain();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // v7.H
    public void onComplete() {
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.error.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(this.sourceMode == 0) {
            this.queue.offer(object0);
        }
        this.drain();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            if(b0 instanceof C7.j) {
                int v = ((C7.j)b0).requestFusion(3);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (C7.j)b0;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    this.drain();
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
                    this.queue = (C7.j)b0;
                    this.downstream.onSubscribe(this);
                    return;
                }
            }
            this.queue = new io.reactivex.internal.queue.b(this.prefetch);
            this.downstream.onSubscribe(this);
        }
    }
}

