package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.M;
import v7.t;

final class MaybeUnsubscribeOn.UnsubscribeOnMaybeObserver extends AtomicReference implements b, Runnable, t {
    final t downstream;
    b ds;
    final M scheduler;
    private static final long serialVersionUID = 0x2D321DFC37BE109AL;

    public MaybeUnsubscribeOn.UnsubscribeOnMaybeObserver(t t0, M m0) {
        super();
        this.downstream = t0;
        this.scheduler = m0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        b b0 = (b)this.getAndSet(DisposableHelper.DISPOSED);
        if(b0 != DisposableHelper.DISPOSED) {
            this.ds = b0;
            this.scheduler.scheduleDirect(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
    }

    @Override
    public void run() {
        this.ds.dispose();
    }
}

