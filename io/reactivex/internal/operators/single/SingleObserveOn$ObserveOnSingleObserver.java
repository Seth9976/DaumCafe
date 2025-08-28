package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.M;
import v7.Q;

final class SingleObserveOn.ObserveOnSingleObserver extends AtomicReference implements b, Runnable, Q {
    final Q downstream;
    Throwable error;
    final M scheduler;
    private static final long serialVersionUID = 0x30F5FCCCEE5FCF85L;
    Object value;

    public SingleObserveOn.ObserveOnSingleObserver(Q q0, M m0) {
        super();
        this.downstream = q0;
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

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.error = throwable0;
        DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.value = object0;
        DisposableHelper.replace(this, this.scheduler.scheduleDirect(this));
    }

    @Override
    public void run() {
        Throwable throwable0 = this.error;
        if(throwable0 != null) {
            this.downstream.onError(throwable0);
            return;
        }
        this.downstream.onSuccess(this.value);
    }
}

