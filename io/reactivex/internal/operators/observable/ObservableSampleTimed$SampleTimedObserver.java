package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.M;

abstract class ObservableSampleTimed.SampleTimedObserver extends AtomicReference implements b, Runnable, H {
    final H downstream;
    final long period;
    final M scheduler;
    private static final long serialVersionUID = 0xCF2EF70693764EADL;
    final AtomicReference timer;
    final TimeUnit unit;
    b upstream;

    public ObservableSampleTimed.SampleTimedObserver(H h0, long v, TimeUnit timeUnit0, M m0) {
        super();
        this.timer = new AtomicReference();
        this.downstream = h0;
        this.period = v;
        this.unit = timeUnit0;
        this.scheduler = m0;
    }

    public void cancelTimer() {
        DisposableHelper.dispose(this.timer);
    }

    public abstract void complete();

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.cancelTimer();
        this.upstream.dispose();
    }

    public void emit() {
        Object object0 = this.getAndSet(null);
        if(object0 != null) {
            this.downstream.onNext(object0);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        this.cancelTimer();
        this.complete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.cancelTimer();
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.lazySet(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
            b b1 = this.scheduler.schedulePeriodicallyDirect(this, this.period, this.period, this.unit);
            DisposableHelper.replace(this.timer, b1);
        }
    }
}

