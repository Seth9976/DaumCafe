package io.reactivex.internal.observers;

import A7.a;
import A7.g;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.L;
import io.reactivex.observers.e;
import java.util.concurrent.atomic.AtomicReference;
import v7.H;

public final class LambdaObserver extends AtomicReference implements b, e, H {
    final a onComplete;
    final g onError;
    final g onNext;
    final g onSubscribe;
    private static final long serialVersionUID = 0x9B5ED57B794EA334L;

    public LambdaObserver(g g0, g g1, a a0, g g2) {
        super();
        this.onNext = g0;
        this.onError = g1;
        this.onComplete = a0;
        this.onSubscribe = g2;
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

    @Override  // v7.H
    public void onComplete() {
        if(!this.isDisposed()) {
            this.lazySet(DisposableHelper.DISPOSED);
            try {
                this.onComplete.run();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                F7.a.onError(throwable0);
            }
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(!this.isDisposed()) {
            this.lazySet(DisposableHelper.DISPOSED);
            try {
                this.onError.accept(throwable0);
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                F7.a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
            }
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        if(!this.isDisposed()) {
            try {
                this.onNext.accept(object0);
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                ((b)this.get()).dispose();
                this.onError(throwable0);
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            try {
                this.onSubscribe.accept(this);
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                b0.dispose();
                this.onError(throwable0);
            }
        }
    }
}

