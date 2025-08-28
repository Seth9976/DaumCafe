package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.d;
import v7.g;

final class ObservableConcatWithCompletable.ConcatWithObserver extends AtomicReference implements b, H, d {
    final H downstream;
    boolean inCompletable;
    g other;
    private static final long serialVersionUID = 0xE4E2F9B100804188L;

    public ObservableConcatWithCompletable.ConcatWithObserver(H h0, g g0) {
        super();
        this.downstream = h0;
        this.other = g0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H, v7.d
    public void onComplete() {
        if(this.inCompletable) {
            this.downstream.onComplete();
            return;
        }
        this.inCompletable = true;
        DisposableHelper.replace(this, null);
        g g0 = this.other;
        this.other = null;
        g0.subscribe(this);
    }

    @Override  // v7.H, v7.d
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H, v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0) && !this.inCompletable) {
            this.downstream.onSubscribe(this);
        }
    }
}

