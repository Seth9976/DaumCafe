package io.reactivex.internal.observers;

import A7.g;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.L;
import io.reactivex.observers.e;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

public final class ConsumerSingleObserver extends AtomicReference implements b, e, Q {
    final g onError;
    final g onSuccess;
    private static final long serialVersionUID = 0x9EB00EEA81AA343DL;

    public ConsumerSingleObserver(g g0, g g1) {
        super();
        this.onSuccess = g0;
        this.onError = g1;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.observers.e
    public boolean hasCustomOnError() {
        return this.onError != L.ON_ERROR_MISSING;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
        }
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(object0);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            a.onError(throwable0);
        }
    }
}

