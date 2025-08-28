package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import v7.M;
import v7.d;

final class CompletableDelay.Delay extends AtomicReference implements b, Runnable, d {
    final long delay;
    final boolean delayError;
    final d downstream;
    Throwable error;
    final M scheduler;
    private static final long serialVersionUID = 465972761105851022L;
    final TimeUnit unit;

    public CompletableDelay.Delay(d d0, long v, TimeUnit timeUnit0, M m0, boolean z) {
        super();
        this.downstream = d0;
        this.delay = v;
        this.unit = timeUnit0;
        this.scheduler = m0;
        this.delayError = z;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.d
    public void onComplete() {
        DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, this.delay, this.unit));
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        DisposableHelper.replace(this, this.scheduler.scheduleDirect(this, (this.delayError ? this.delay : 0L), this.unit));
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override
    public void run() {
        Throwable throwable0 = this.error;
        this.error = null;
        if(throwable0 != null) {
            this.downstream.onError(throwable0);
            return;
        }
        this.downstream.onComplete();
    }
}

