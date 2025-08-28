package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableSubscribeOn.SubscribeOnObserver extends AtomicReference implements b, H {
    final H downstream;
    private static final long serialVersionUID = 0x70559C6A66BE0138L;
    final AtomicReference upstream;

    public ObservableSubscribeOn.SubscribeOnObserver(H h0) {
        super();
        this.downstream = h0;
        this.upstream = new AtomicReference();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this.upstream);
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.H
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this.upstream, b0);
    }

    public void setDisposable(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

