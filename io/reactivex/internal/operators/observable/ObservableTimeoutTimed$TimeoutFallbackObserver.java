package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;
import v7.L;

final class ObservableTimeoutTimed.TimeoutFallbackObserver extends AtomicReference implements b, H3, H {
    final H downstream;
    F fallback;
    final AtomicLong index;
    private static final long serialVersionUID = 3764492702657003550L;
    final SequentialDisposable task;
    final long timeout;
    final TimeUnit unit;
    final AtomicReference upstream;
    final L worker;

    public ObservableTimeoutTimed.TimeoutFallbackObserver(H h0, long v, TimeUnit timeUnit0, L l0, F f0) {
        super();
        this.downstream = h0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.worker = l0;
        this.fallback = f0;
        this.task = new SequentialDisposable();
        this.index = new AtomicLong();
        this.upstream = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
        this.worker.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onError(throwable0);
            this.worker.dispose();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        long v = this.index.get();
        if(v != 0x7FFFFFFFFFFFFFFFL && this.index.compareAndSet(v, v + 1L)) {
            ((b)this.task.get()).dispose();
            this.downstream.onNext(object0);
            this.startTimeout(v + 1L);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.upstream, b0);
    }

    @Override  // io.reactivex.internal.operators.observable.H3
    public void onTimeout(long v) {
        if(this.index.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            DisposableHelper.dispose(this.upstream);
            F f0 = this.fallback;
            this.fallback = null;
            f0.subscribe(new G3(this.downstream, this));
            this.worker.dispose();
        }
    }

    public void startTimeout(long v) {
        I3 i30 = new I3(v, this);
        b b0 = this.worker.schedule(i30, this.timeout, this.unit);
        this.task.replace(b0);
    }
}

