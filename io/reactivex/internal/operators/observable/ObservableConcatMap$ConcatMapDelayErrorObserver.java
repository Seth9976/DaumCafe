package io.reactivex.internal.operators.observable;

import A7.o;
import C7.j;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.util.AtomicThrowable;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

final class ObservableConcatMap.ConcatMapDelayErrorObserver extends AtomicInteger implements b, H {
    static final class DelayErrorInnerObserver extends AtomicReference implements H {
        final H downstream;
        final ObservableConcatMap.ConcatMapDelayErrorObserver parent;
        private static final long serialVersionUID = 0x245CA3BDFB16B82CL;

        public DelayErrorInnerObserver(H h0, ObservableConcatMap.ConcatMapDelayErrorObserver observableConcatMap$ConcatMapDelayErrorObserver0) {
            super();
            this.downstream = h0;
            this.parent = observableConcatMap$ConcatMapDelayErrorObserver0;
        }

        public void dispose() {
            DisposableHelper.dispose(this);
        }

        @Override  // v7.H
        public void onComplete() {
            this.parent.active = false;
            this.parent.drain();
        }

        @Override  // v7.H
        public void onError(Throwable throwable0) {
            ObservableConcatMap.ConcatMapDelayErrorObserver observableConcatMap$ConcatMapDelayErrorObserver0 = this.parent;
            if(observableConcatMap$ConcatMapDelayErrorObserver0.error.addThrowable(throwable0)) {
                if(!observableConcatMap$ConcatMapDelayErrorObserver0.tillTheEnd) {
                    observableConcatMap$ConcatMapDelayErrorObserver0.upstream.dispose();
                }
                observableConcatMap$ConcatMapDelayErrorObserver0.active = false;
                observableConcatMap$ConcatMapDelayErrorObserver0.drain();
                return;
            }
            a.onError(throwable0);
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
    volatile boolean cancelled;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable error;
    final o mapper;
    final DelayErrorInnerObserver observer;
    C7.o queue;
    private static final long serialVersionUID = 0x9F88BB6078833019L;
    int sourceMode;
    final boolean tillTheEnd;
    b upstream;

    public ObservableConcatMap.ConcatMapDelayErrorObserver(H h0, o o0, int v, boolean z) {
        super();
        this.downstream = h0;
        this.mapper = o0;
        this.bufferSize = v;
        this.tillTheEnd = z;
        this.error = new AtomicThrowable();
        this.observer = new DelayErrorInnerObserver(h0, this);
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.observer.dispose();
    }

    public void drain() {
        Object object1;
        F f0;
        Object object0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        H h0 = this.downstream;
        C7.o o0 = this.queue;
        AtomicThrowable atomicThrowable0 = this.error;
        while(true) {
            if(!this.active) {
                if(this.cancelled) {
                    o0.clear();
                    return;
                }
                if(!this.tillTheEnd && ((Throwable)atomicThrowable0.get()) != null) {
                    o0.clear();
                    this.cancelled = true;
                    h0.onError(atomicThrowable0.terminate());
                    return;
                }
                try {
                    boolean z = this.done;
                    object0 = o0.poll();
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.cancelled = true;
                    this.upstream.dispose();
                    atomicThrowable0.addThrowable(throwable0);
                    h0.onError(atomicThrowable0.terminate());
                    return;
                }
                if(z && object0 == null) {
                    this.cancelled = true;
                    Throwable throwable1 = atomicThrowable0.terminate();
                    if(throwable1 != null) {
                        h0.onError(throwable1);
                        return;
                    }
                    h0.onComplete();
                    return;
                }
                if(object0 != null) {
                    try {
                        f0 = (F)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null ObservableSource");
                    }
                    catch(Throwable throwable2) {
                        c.throwIfFatal(throwable2);
                        this.cancelled = true;
                        this.upstream.dispose();
                        o0.clear();
                        atomicThrowable0.addThrowable(throwable2);
                        h0.onError(atomicThrowable0.terminate());
                        return;
                    }
                    if(f0 instanceof Callable) {
                        try {
                            object1 = ((Callable)f0).call();
                            if(object1 == null || this.cancelled) {
                                continue;
                            }
                        }
                        catch(Throwable throwable3) {
                            c.throwIfFatal(throwable3);
                            atomicThrowable0.addThrowable(throwable3);
                            continue;
                        }
                        h0.onNext(object1);
                        continue;
                    }
                    else {
                        this.active = true;
                        f0.subscribe(this.observer);
                    }
                }
            }
            if(this.decrementAndGet() == 0) {
                break;
            }
        }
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
            if(b0 instanceof j) {
                int v = ((j)b0).requestFusion(3);
                if(v == 1) {
                    this.sourceMode = 1;
                    this.queue = (j)b0;
                    this.done = true;
                    this.downstream.onSubscribe(this);
                    this.drain();
                    return;
                }
                if(v == 2) {
                    this.sourceMode = 2;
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

