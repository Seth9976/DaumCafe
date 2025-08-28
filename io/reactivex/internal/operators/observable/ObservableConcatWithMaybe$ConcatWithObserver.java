package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;
import v7.q;
import v7.t;
import v7.w;

final class ObservableConcatWithMaybe.ConcatWithObserver extends AtomicReference implements b, H, t {
    final H downstream;
    boolean inMaybe;
    w other;
    private static final long serialVersionUID = 0xE4E2F9B100804188L;

    public ObservableConcatWithMaybe.ConcatWithObserver(H h0, w w0) {
        super();
        this.downstream = h0;
        this.other = w0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H, v7.t
    public void onComplete() {
        if(this.inMaybe) {
            this.downstream.onComplete();
            return;
        }
        this.inMaybe = true;
        DisposableHelper.replace(this, null);
        w w0 = this.other;
        this.other = null;
        ((q)w0).subscribe(this);
    }

    @Override  // v7.H, v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H, v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0) && !this.inMaybe) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.downstream.onNext(object0);
        this.downstream.onComplete();
    }
}

