package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import v7.t;

public final class z implements b, t {
    public final t b;
    public final A7.b c;
    public b d;

    public z(t t0, A7.b b0) {
        super();
        this.b = t0;
        this.c = b0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d.dispose();
        this.d = DisposableHelper.DISPOSED;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d.isDisposed();
    }

    @Override  // v7.t
    public void onComplete() {
        t t0;
        try {
            t0 = this.b;
            this.d = DisposableHelper.DISPOSED;
            this.c.accept(null, null);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            t0.onError(throwable0);
            return;
        }
        t0.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        try {
            this.d = DisposableHelper.DISPOSED;
            this.c.accept(null, throwable0);
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
        }
        this.b.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.d, b0)) {
            this.d = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        t t0;
        try {
            t0 = this.b;
            this.d = DisposableHelper.DISPOSED;
            this.c.accept(object0, null);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            t0.onError(throwable0);
            return;
        }
        t0.onSuccess(object0);
    }
}

