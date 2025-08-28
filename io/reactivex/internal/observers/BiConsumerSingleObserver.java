package io.reactivex.internal.observers;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

public final class BiConsumerSingleObserver extends AtomicReference implements b, Q {
    final A7.b onCallback;
    private static final long serialVersionUID = 0x44996DC9AB295821L;

    public BiConsumerSingleObserver(A7.b b0) {
        super();
        this.onCallback = b0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        try {
            this.lazySet(DisposableHelper.DISPOSED);
            this.onCallback.accept(null, throwable0);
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
        try {
            this.lazySet(DisposableHelper.DISPOSED);
            this.onCallback.accept(object0, null);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            a.onError(throwable0);
        }
    }
}

