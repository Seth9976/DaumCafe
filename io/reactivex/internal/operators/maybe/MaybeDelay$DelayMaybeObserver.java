package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v7.M;
import v7.t;

final class MaybeDelay.DelayMaybeObserver extends AtomicReference implements b, Runnable, t {
    final long delay;
    final t downstream;
    Throwable error;
    final M scheduler;
    private static final long serialVersionUID = 5566860102500855068L;
    final TimeUnit unit;
    Object value;

    public MaybeDelay.DelayMaybeObserver(t t0, long v, TimeUnit timeUnit0, M m0) {
        super();
        this.downstream = t0;
        this.delay = v;
        this.unit = timeUnit0;
        this.scheduler = m0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t
    public void onComplete() {
        this.schedule();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        this.schedule();
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.value = object0;
        this.schedule();
    }

    @Override
    public void run() {
        Throwable throwable0 = this.error;
        if(throwable0 != null) {
            this.downstream.onError(throwable0);
            return;
        }
        Object object0 = this.value;
        if(object0 != null) {
            this.downstream.onSuccess(object0);
            return;
        }
        this.downstream.onComplete();
    }

    public void schedule() {
        DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, this.delay, this.unit));
    }
}

