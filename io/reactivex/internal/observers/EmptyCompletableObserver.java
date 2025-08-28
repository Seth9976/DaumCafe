package io.reactivex.internal.observers;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.e;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;

public final class EmptyCompletableObserver extends AtomicReference implements b, e, d {
    private static final long serialVersionUID = 0x974A57D8EA57E4DAL;

    public EmptyCompletableObserver() {
        super();
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.observers.e
    public boolean hasCustomOnError() {
        return false;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.d
    public void onComplete() {
        this.lazySet(DisposableHelper.DISPOSED);
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.lazySet(DisposableHelper.DISPOSED);
        a.onError(new OnErrorNotImplementedException(throwable0));
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

