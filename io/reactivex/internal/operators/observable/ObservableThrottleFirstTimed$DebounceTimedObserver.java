package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.L;

final class ObservableThrottleFirstTimed.DebounceTimedObserver extends AtomicReference implements b, Runnable, H {
    boolean done;
    final H downstream;
    volatile boolean gate;
    private static final long serialVersionUID = 0xAEBF798AFBE73BFL;
    final long timeout;
    final TimeUnit unit;
    b upstream;
    final L worker;

    public ObservableThrottleFirstTimed.DebounceTimedObserver(H h0, long v, TimeUnit timeUnit0, L l0) {
        super();
        this.downstream = h0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.worker = l0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
        this.worker.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.worker.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        if(!this.done) {
            this.done = true;
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.downstream.onError(throwable0);
        this.worker.dispose();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(!this.gate && !this.done) {
            this.gate = true;
            this.downstream.onNext(object0);
            b b0 = (b)this.get();
            if(b0 != null) {
                b0.dispose();
            }
            DisposableHelper.replace(this, this.worker.schedule(this, this.timeout, this.unit));
        }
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
        this.gate = false;
    }
}

