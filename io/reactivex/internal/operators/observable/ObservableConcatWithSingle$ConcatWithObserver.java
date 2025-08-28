package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.Q;
import v7.U;

final class ObservableConcatWithSingle.ConcatWithObserver extends AtomicReference implements b, H, Q {
    final H downstream;
    boolean inSingle;
    U other;
    private static final long serialVersionUID = 0xE4E2F9B100804188L;

    public ObservableConcatWithSingle.ConcatWithObserver(H h0, U u0) {
        super();
        this.downstream = h0;
        this.other = u0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        this.inSingle = true;
        DisposableHelper.replace(this, null);
        U u0 = this.other;
        this.other = null;
        u0.subscribe(this);
    }

    @Override  // v7.H, v7.Q
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H, v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0) && !this.inSingle) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.downstream.onNext(object0);
        this.downstream.onComplete();
    }
}

