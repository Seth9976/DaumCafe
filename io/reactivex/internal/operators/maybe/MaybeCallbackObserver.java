package io.reactivex.internal.operators.maybe;

import A7.a;
import A7.g;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.L;
import io.reactivex.observers.e;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

public final class MaybeCallbackObserver extends AtomicReference implements b, e, t {
    final a onComplete;
    final g onError;
    final g onSuccess;
    private static final long serialVersionUID = 0xABAA5414D0791FE6L;

    public MaybeCallbackObserver(g g0, g g1, a a0) {
        super();
        this.onSuccess = g0;
        this.onError = g1;
        this.onComplete = a0;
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
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t
    public void onComplete() {
        this.lazySet(DisposableHelper.DISPOSED);
        try {
            this.onComplete.run();
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            F7.a.onError(throwable0);
        }
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.lazySet(DisposableHelper.DISPOSED);
        try {
            this.onError.accept(throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            F7.a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
        }
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.lazySet(DisposableHelper.DISPOSED);
        try {
            this.onSuccess.accept(object0);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            F7.a.onError(throwable0);
        }
    }
}

