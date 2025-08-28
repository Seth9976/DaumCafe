package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.L;

final class ObservableThrottleLatest.ThrottleLatestObserver extends AtomicInteger implements b, Runnable, H {
    volatile boolean cancelled;
    volatile boolean done;
    final H downstream;
    final boolean emitLast;
    Throwable error;
    final AtomicReference latest;
    private static final long serialVersionUID = 0x8CDC3D32432535EAL;
    final long timeout;
    volatile boolean timerFired;
    boolean timerRunning;
    final TimeUnit unit;
    b upstream;
    final L worker;

    public ObservableThrottleLatest.ThrottleLatestObserver(H h0, long v, TimeUnit timeUnit0, L l0, boolean z) {
        super();
        this.downstream = h0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.worker = l0;
        this.emitLast = z;
        this.latest = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
        this.upstream.dispose();
        this.worker.dispose();
        if(this.getAndIncrement() == 0) {
            this.latest.lazySet(null);
        }
    }

    public void drain() {
        if(this.getAndIncrement() != 0) {
            return;
        }
        AtomicReference atomicReference0 = this.latest;
        H h0 = this.downstream;
        int v = 1;
        while(true) {
            if(this.cancelled) {
                atomicReference0.lazySet(null);
                return;
            }
            boolean z = this.done;
            if(z && this.error != null) {
                atomicReference0.lazySet(null);
                h0.onError(this.error);
                this.worker.dispose();
                return;
            }
            boolean z1 = atomicReference0.get() == null;
            if(z) {
                Object object0 = atomicReference0.getAndSet(null);
                if(!z1 && this.emitLast) {
                    h0.onNext(object0);
                }
                h0.onComplete();
                this.worker.dispose();
                return;
            }
            if(!z1) {
                if(this.timerRunning && !this.timerFired) {
                    goto label_28;
                }
            }
            else if(this.timerFired) {
                this.timerRunning = false;
                this.timerFired = false;
                goto label_28;
            }
            else {
            label_28:
                v = this.addAndGet(-v);
                if(v != 0) {
                    continue;
                }
                return;
            }
            h0.onNext(atomicReference0.getAndSet(null));
            this.timerFired = false;
            this.timerRunning = true;
            this.worker.schedule(this, this.timeout, this.unit);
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
        this.error = throwable0;
        this.done = true;
        this.drain();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.latest.set(object0);
        this.drain();
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override
    public void run() {
        this.timerFired = true;
        this.drain();
    }
}

