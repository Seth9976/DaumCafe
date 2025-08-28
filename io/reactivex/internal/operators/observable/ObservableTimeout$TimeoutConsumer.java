package io.reactivex.internal.operators.observable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

final class ObservableTimeout.TimeoutConsumer extends AtomicReference implements b, H {
    final long idx;
    final E3 parent;
    private static final long serialVersionUID = 0x78DB4EF70799EE01L;

    public ObservableTimeout.TimeoutConsumer(long v, E3 e30) {
        super();
        this.idx = v;
        this.parent = e30;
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
        Object object0 = this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(object0 != disposableHelper0) {
            this.lazySet(disposableHelper0);
            this.parent.onTimeout(this.idx);
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        Object object0 = this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(object0 != disposableHelper0) {
            this.lazySet(disposableHelper0);
            this.parent.onTimeoutError(this.idx, throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        b b0 = (b)this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(b0 != disposableHelper0) {
            b0.dispose();
            this.lazySet(disposableHelper0);
            this.parent.onTimeout(this.idx);
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

