package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.queue.a;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.processors.l;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.o;

final class FlowableWindowBoundary.WindowBoundaryMainSubscriber extends AtomicInteger implements Runnable, d, o {
    static final Object NEXT_WINDOW = null;
    final U3 boundarySubscriber;
    final int capacityHint;
    volatile boolean done;
    final c downstream;
    long emitted;
    final AtomicThrowable errors;
    final a queue;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x1EFD47EB1FC2A3A0L;
    final AtomicBoolean stopWindows;
    final AtomicReference upstream;
    l window;
    final AtomicInteger windows;

    static {
        FlowableWindowBoundary.WindowBoundaryMainSubscriber.NEXT_WINDOW = new Object();
    }

    public FlowableWindowBoundary.WindowBoundaryMainSubscriber(c c0, int v) {
        super();
        this.downstream = c0;
        this.capacityHint = v;
        this.boundarySubscriber = new U3(this);
        this.upstream = new AtomicReference();
        this.windows = new AtomicInteger(1);
        this.queue = new a();
        this.errors = new AtomicThrowable();
        this.stopWindows = new AtomicBoolean();
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        if(this.stopWindows.compareAndSet(false, true)) {
            this.boundarySubscriber.dispose();
            if(this.windows.decrementAndGet() == 0) {
                SubscriptionHelper.cancel(this.upstream);
            }
        }
    }

    public void drain() {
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
            if(object0 == FlowableWindowBoundary.WindowBoundaryMainSubscriber.NEXT_WINDOW) {
                if(l0 != null) {
                    this.window = null;
                    l0.onComplete();
                }
                if(!this.stopWindows.get()) {
                    l l1 = l.create(this.capacityHint, this);
                    this.window = l1;
                    this.windows.getAndIncrement();
                    if(v == this.requested.get()) {
                        SubscriptionHelper.cancel(this.upstream);
                        this.boundarySubscriber.dispose();
                        atomicThrowable0.addThrowable(new MissingBackpressureException("Could not deliver a window due to lack of requests"));
                        this.done = true;
                    }
                    else {
                        ++v;
                        c0.onNext(l1);
                    }
                }
            }
            else {
                l0.onNext(object0);
            }
        }
    }

    public void innerComplete() {
        SubscriptionHelper.cancel(this.upstream);
        this.done = true;
        this.drain();
    }

    public void innerError(Throwable throwable0) {
        SubscriptionHelper.cancel(this.upstream);
        if(this.errors.addThrowable(throwable0)) {
            this.done = true;
            this.drain();
            return;
        }
        F7.a.onError(throwable0);
    }

    public void innerNext() {
        this.queue.offer(FlowableWindowBoundary.WindowBoundaryMainSubscriber.NEXT_WINDOW);
        this.drain();
    }

    @Override  // v7.o
    public void onComplete() {
        this.boundarySubscriber.dispose();
        this.done = true;
        this.drain();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.boundarySubscriber.dispose();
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
        SubscriptionHelper.setOnce(this.upstream, d0, 0x7FFFFFFFFFFFFFFFL);
    }

    @Override  // oe.d
    public void request(long v) {
        io.reactivex.internal.util.c.add(this.requested, v);
    }

    @Override
    public void run() {
        if(this.windows.decrementAndGet() == 0) {
            SubscriptionHelper.cancel(this.upstream);
        }
    }
}

