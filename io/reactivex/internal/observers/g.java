package io.reactivex.internal.observers;

import A7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.EmptyDisposable;
import v7.H;

public final class g implements b, H {
    public final H b;
    public final A7.g c;
    public final a d;
    public b e;

    public g(H h0, A7.g g0, a a0) {
        super();
        this.b = h0;
        this.c = g0;
        this.d = a0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        b b0 = this.e;
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(b0 != disposableHelper0) {
            try {
                this.e = disposableHelper0;
                this.d.run();
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                F7.a.onError(throwable0);
            }
            b0.dispose();
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.e.isDisposed();
    }

    @Override  // v7.H
    public void onComplete() {
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(this.e != disposableHelper0) {
            this.e = disposableHelper0;
            this.b.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(this.e != disposableHelper0) {
            this.e = disposableHelper0;
            this.b.onError(throwable0);
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.b.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        H h0;
        try {
            h0 = this.b;
            this.c.accept(b0);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            b0.dispose();
            this.e = DisposableHelper.DISPOSED;
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        if(DisposableHelper.validate(this.e, b0)) {
            this.e = b0;
            h0.onSubscribe(this);
        }
    }
}

