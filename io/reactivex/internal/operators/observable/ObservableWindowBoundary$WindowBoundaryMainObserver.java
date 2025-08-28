package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.subjects.l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableWindowBoundary.WindowBoundaryMainObserver extends AtomicInteger implements b, Runnable, H {
    static final Object NEXT_WINDOW = null;
    final T3 boundaryObserver;
    final int capacityHint;
    volatile boolean done;
    final H downstream;
    final AtomicThrowable errors;
    final a queue;
    private static final long serialVersionUID = 0x1EFD47EB1FC2A3A0L;
    final AtomicBoolean stopWindows;
    final AtomicReference upstream;
    l window;
    final AtomicInteger windows;

    static {
        ObservableWindowBoundary.WindowBoundaryMainObserver.NEXT_WINDOW = new Object();
    }

    public ObservableWindowBoundary.WindowBoundaryMainObserver(H h0, int v) {
        super();
        this.downstream = h0;
        this.capacityHint = v;
        this.boundaryObserver = new T3(this);
        this.upstream = new AtomicReference();
        this.windows = new AtomicInteger(1);
        this.queue = new a();
        this.errors = new AtomicThrowable();
        this.stopWindows = new AtomicBoolean();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.stopWindows.compareAndSet(false, true)) {
            this.boundaryObserver.dispose();
            if(this.windows.decrementAndGet() == 0) {
                DisposableHelper.dispose(this.upstream);
            }
        }
    }

    public void drain() {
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
            if(object0 == ObservableWindowBoundary.WindowBoundaryMainObserver.NEXT_WINDOW) {
                if(l0 != null) {
                    this.window = null;
                    l0.onComplete();
                }
                if(!this.stopWindows.get()) {
                    l l1 = l.create(this.capacityHint, this);
                    this.window = l1;
                    this.windows.getAndIncrement();
                    h0.onNext(l1);
                }
            }
            else {
                l0.onNext(object0);
            }
        }
    }

    public void innerComplete() {
        DisposableHelper.dispose(this.upstream);
        this.done = true;
        this.drain();
    }

    public void innerError(Throwable throwable0) {
        DisposableHelper.dispose(this.upstream);
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    public void innerNext() {
        this.queue.offer(ObservableWindowBoundary.WindowBoundaryMainObserver.NEXT_WINDOW);
        this.drain();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.stopWindows.get();
    }

    @Override  // v7.H
    public void onComplete() {
        this.boundaryObserver.dispose();
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.boundaryObserver.dispose();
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
        if(DisposableHelper.setOnce(this.upstream, b0)) {
            this.innerNext();
        }
    }

    @Override
    public void run() {
        if(this.windows.decrementAndGet() == 0) {
            DisposableHelper.dispose(this.upstream);
        }
    }
}

