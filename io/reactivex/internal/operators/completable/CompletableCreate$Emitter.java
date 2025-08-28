package io.reactivex.internal.operators.completable;

import A7.f;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.c;
import v7.d;

final class CompletableCreate.Emitter extends AtomicReference implements b, c {
    final d downstream;
    private static final long serialVersionUID = 0xDDC22E67DCC87E5CL;

    public CompletableCreate.Emitter(d d0) {
        super();
        this.downstream = d0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.c, io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.c
    public void onComplete() {
        Object object0 = this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(object0 != disposableHelper0) {
            b b0 = (b)this.getAndSet(disposableHelper0);
            if(b0 != disposableHelper0) {
                try {
                    this.downstream.onComplete();
                }
                catch(Throwable throwable0) {
                    if(b0 != null) {
                        b0.dispose();
                    }
                    throw throwable0;
                }
                if(b0 != null) {
                    b0.dispose();
                }
            }
        }
    }

    @Override  // v7.c
    public void onError(Throwable throwable0) {
        if(!this.tryOnError(throwable0)) {
            a.onError(throwable0);
        }
    }

    @Override  // v7.c
    public void setCancellable(f f0) {
        this.setDisposable(new CancellableDisposable(f0));
    }

    @Override  // v7.c
    public void setDisposable(b b0) {
        DisposableHelper.set(this, b0);
    }

    @Override
    public String toString() {
        return CompletableCreate.Emitter.class.getSimpleName() + "{" + super.toString() + "}";
    }

    @Override  // v7.c
    public boolean tryOnError(Throwable throwable0) {
        if(throwable0 == null) {
            throwable0 = new NullPointerException("onError called with null. Null values are generally not allowed in 2.x operators and sources.");
        }
        Object object0 = this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(object0 != disposableHelper0) {
            b b0 = (b)this.getAndSet(disposableHelper0);
            if(b0 != disposableHelper0) {
                try {
                    this.downstream.onError(throwable0);
                }
                catch(Throwable throwable1) {
                    if(b0 != null) {
                        b0.dispose();
                    }
                    throw throwable1;
                }
                if(b0 != null) {
                    b0.dispose();
                }
                return true;
            }
        }
        return false;
    }
}

