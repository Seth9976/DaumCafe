package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.subjects.l;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;

final class ObservableWindowBoundarySupplier.WindowBoundaryMainObserver extends AtomicInteger implements b, Runnable, H {
    static final a4 BOUNDARY_DISPOSED = null;
    static final Object NEXT_WINDOW = null;
    final AtomicReference boundaryObserver;
    final int capacityHint;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable errors;
    final Callable other;
    final a queue;
    private static final long serialVersionUID = 0x1EFD47EB1FC2A3A0L;
    final AtomicBoolean stopWindows;
    b upstream;
    l window;
    final AtomicInteger windows;

    static {
        ObservableWindowBoundarySupplier.WindowBoundaryMainObserver.BOUNDARY_DISPOSED = new a4(null);
        ObservableWindowBoundarySupplier.WindowBoundaryMainObserver.NEXT_WINDOW = new Object();
    }

    public ObservableWindowBoundarySupplier.WindowBoundaryMainObserver(H h0, int v, Callable callable0) {
        super();
        this.downstream = h0;
        this.capacityHint = v;
        this.boundaryObserver = new AtomicReference();
        this.windows = new AtomicInteger(1);
        this.queue = new a();
        this.errors = new AtomicThrowable();
        this.stopWindows = new AtomicBoolean();
        this.other = callable0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.stopWindows.compareAndSet(false, true)) {
            this.disposeBoundary();
            if(this.windows.decrementAndGet() == 0) {
                this.upstream.dispose();
            }
        }
    }

    public void disposeBoundary() {
        b b0 = (b)this.boundaryObserver.getAndSet(ObservableWindowBoundarySupplier.WindowBoundaryMainObserver.BOUNDARY_DISPOSED);
        if(b0 != null && b0 != ObservableWindowBoundarySupplier.WindowBoundaryMainObserver.BOUNDARY_DISPOSED) {
            b0.dispose();
        }
    }

    public void drain() {
        F f0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        H h0 = this.downstream;
        a a0 = this.queue;
        AtomicThrowable atomicThrowable0 = this.errors;
        int v = 1;
        while(true) {
            if(this.windows.get() == 0) {
                a0.clear();
                this.window = null;
                return;
            }
            l l0 = this.window;
            boolean z = this.done;
            if(z && atomicThrowable0.get() != null) {
                a0.clear();
                Throwable throwable0 = atomicThrowable0.terminate();
                if(l0 != null) {
                    this.window = null;
                    l0.onError(throwable0);
                }
                h0.onError(throwable0);
                return;
            }
            Object object0 = a0.poll();
            if(z && object0 == null) {
                Throwable throwable1 = atomicThrowable0.terminate();
                if(throwable1 == null) {
                    if(l0 != null) {
                        this.window = null;
                        l0.onComplete();
                    }
                    h0.onComplete();
                    return;
                }
                if(l0 != null) {
                    this.window = null;
                    l0.onError(throwable1);
                }
                h0.onError(throwable1);
                return;
            }
            if(object0 == null) {
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            if(object0 == ObservableWindowBoundarySupplier.WindowBoundaryMainObserver.NEXT_WINDOW) {
                if(l0 != null) {
                    this.window = null;
                    l0.onComplete();
                }
                if(!this.stopWindows.get()) {
                    l l1 = l.create(this.capacityHint, this);
                    this.window = l1;
                    this.windows.getAndIncrement();
                    try {
                        f0 = (F)N.requireNonNull(this.other.call(), "The other Callable returned a null ObservableSource");
                    }
                    catch(Throwable throwable2) {
                        c.throwIfFatal(throwable2);
                        atomicThrowable0.addThrowable(throwable2);
                        this.done = true;
                        continue;
                    }
                    a4 a40 = new a4(this);
                    AtomicReference atomicReference0 = this.boundaryObserver;
                    do {
                        if(atomicReference0.compareAndSet(null, a40)) {
                            f0.subscribe(a40);
                            h0.onNext(l1);
                            break;
                        }
                    }
                    while(atomicReference0.get() == null);
                }
            }
            else {
                l0.onNext(object0);
            }
        }
    }

    public void innerComplete() {
        this.upstream.dispose();
        this.done = true;
        this.drain();
    }

    public void innerError(Throwable throwable0) {
        this.upstream.dispose();
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    public void innerNext(a4 a40) {
        AtomicReference atomicReference0 = this.boundaryObserver;
        while(!atomicReference0.compareAndSet(a40, null) && atomicReference0.get() == a40) {
        }
        this.queue.offer(ObservableWindowBoundarySupplier.WindowBoundaryMainObserver.NEXT_WINDOW);
        this.drain();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.stopWindows.get();
    }

    @Override  // v7.H
    public void onComplete() {
        this.disposeBoundary();
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.disposeBoundary();
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.queue.offer(object0);
        this.drain();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
            this.queue.offer(ObservableWindowBoundarySupplier.WindowBoundaryMainObserver.NEXT_WINDOW);
            this.drain();
        }
    }

    @Override
    public void run() {
        if(this.windows.decrementAndGet() == 0) {
            this.upstream.dispose();
        }
    }
}

