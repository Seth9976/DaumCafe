package io.reactivex.internal.observers;

import A7.a;
import A7.g;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.OnErrorNotImplementedException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.observers.e;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;

public final class CallbackCompletableObserver extends AtomicReference implements g, b, e, d {
    final a onComplete;
    final g onError;
    private static final long serialVersionUID = 0xC37999502F055A56L;

    public CallbackCompletableObserver(a a0) {
        super();
        this.onError = this;
        this.onComplete = a0;
    }

    public CallbackCompletableObserver(g g0, a a0) {
        super();
        this.onError = g0;
        this.onComplete = a0;
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((Throwable)object0));
    }

    public void accept(Throwable throwable0) {
        F7.a.onError(new OnErrorNotImplementedException(throwable0));
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.observers.e
    public boolean hasCustomOnError() {
        return this.onError != this;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override  // v7.d
    public void onComplete() {
        try {
            this.onComplete.run();
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            F7.a.onError(throwable0);
        }
        this.lazySet(DisposableHelper.DISPOSED);
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        try {
            this.onError.accept(throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            F7.a.onError(throwable1);
        }
        this.lazySet(DisposableHelper.DISPOSED);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }
}

