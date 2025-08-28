package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.processors.l;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber extends AtomicInteger implements Runnable, d, o {
    static final b4 BOUNDARY_DISPOSED = null;
    static final Object NEXT_WINDOW = null;
    final AtomicReference boundarySubscriber;
    final int capacityHint;
    volatile boolean done;
    final c downstream;
    long emitted;
    final AtomicThrowable errors;
    final Callable other;
    final a queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x1EFD47EB1FC2A3A0L;
    final AtomicBoolean stopWindows;
    d upstream;
    l window;
    final AtomicInteger windows;

    static {
        FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber.BOUNDARY_DISPOSED = new b4(null);
        FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber.NEXT_WINDOW = new Object();
    }

    public FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber(c c0, int v, Callable callable0) {
        super();
        this.downstream = c0;
        this.capacityHint = v;
        this.boundarySubscriber = new AtomicReference();
        this.windows = new AtomicInteger(1);
        this.queue = new a();
        this.errors = new AtomicThrowable();
        this.stopWindows = new AtomicBoolean();
        this.other = callable0;
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        if(this.stopWindows.compareAndSet(false, true)) {
            this.disposeBoundary();
            if(this.windows.decrementAndGet() == 0) {
                this.upstream.cancel();
            }
        }
    }

    public void disposeBoundary() {
        b b0 = (b)this.boundarySubscriber.getAndSet(FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber.BOUNDARY_DISPOSED);
        if(b0 != null && b0 != FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber.BOUNDARY_DISPOSED) {
            b0.dispose();
        }
    }

    public void drain() {
        oe.b b0;
        if(this.getAndIncrement() != 0) {
            return;
        }
        c c0 = this.downstream;
        a a0 = this.queue;
        AtomicThrowable atomicThrowable0 = this.errors;
        long v = this.emitted;
        int v1 = 1;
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
                c0.onError(throwable0);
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
                    c0.onComplete();
                    return;
                }
                if(l0 != null) {
                    this.window = null;
                    l0.onError(throwable1);
                }
                c0.onError(throwable1);
                return;
            }
            if(object0 == null) {
                this.emitted = v;
                v1 = this.addAndGet(-v1);
                if(v1 != 0) {
                    continue;
                }
                return;
            }
            if(object0 == FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber.NEXT_WINDOW) {
                if(l0 != null) {
                    this.window = null;
                    l0.onComplete();
                }
                if(this.stopWindows.get()) {
                }
                else if(v == this.requested.get()) {
                    this.upstream.cancel();
                    this.disposeBoundary();
                    atomicThrowable0.addThrowable(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                    this.done = true;
                }
                else {
                    l l1 = l.create(this.capacityHint, this);
                    this.window = l1;
                    this.windows.getAndIncrement();
                    try {
                        b0 = (oe.b)N.requireNonNull(this.other.call(), "The other Callable returned a null Publisher");
                    }
                    catch(Throwable throwable2) {
                        io.reactivex.exceptions.c.throwIfFatal(throwable2);
                        atomicThrowable0.addThrowable(throwable2);
                        this.done = true;
                        continue;
                    }
                    b4 b40 = new b4(this);
                    AtomicReference atomicReference0 = this.boundarySubscriber;
                    do {
                        if(atomicReference0.compareAndSet(null, b40)) {
                            b0.subscribe(b40);
                            ++v;
                            c0.onNext(l1);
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
        this.upstream.cancel();
        this.done = true;
        this.drain();
    }

    public void innerError(Throwable throwable0) {
        this.upstream.cancel();
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    public void innerNext(b4 b40) {
        AtomicReference atomicReference0 = this.boundarySubscriber;
        while(!atomicReference0.compareAndSet(b40, null) && atomicReference0.get() == b40) {
        }
        this.queue.offer(FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber.NEXT_WINDOW);
        this.drain();
    }

    @Override  // v7.o
    public void onComplete() {
        this.disposeBoundary();
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.disposeBoundary();
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.queue.offer(object0);
        this.drain();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            this.queue.offer(FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber.NEXT_WINDOW);
            this.drain();
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        io.reactivex.internal.util.c.add(this.requested, v);
    }

    @Override
    public void run() {
        if(this.windows.decrementAndGet() == 0) {
            this.upstream.cancel();
        }
    }
}

