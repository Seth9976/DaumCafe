package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableWithLatestFromMany.WithLatestInnerObserver extends AtomicReference implements H {
    boolean hasValue;
    final int index;
    final ObservableWithLatestFromMany.WithLatestFromObserver parent;
    private static final long serialVersionUID = 0x2D3210DE62C61A18L;

    public ObservableWithLatestFromMany.WithLatestInnerObserver(ObservableWithLatestFromMany.WithLatestFromObserver observableWithLatestFromMany$WithLatestFromObserver0, int v) {
        super();
        this.parent = observableWithLatestFromMany$WithLatestFromObserver0;
        this.index = v;
    }

    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.H
    public void onComplete() {
        this.parent.innerComplete(this.index, this.hasValue);
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.parent.innerError(this.index, throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(!this.hasValue) {
            this.hasValue = true;
        }
        this.parent.innerNext(this.index, object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

