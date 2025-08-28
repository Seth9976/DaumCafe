package io.reactivex.internal.operators.maybe;

import A7.f;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.CancellableDisposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.s;
import v7.t;

final class MaybeCreate.Emitter extends AtomicReference implements b, s {
    final t downstream;
    private static final long serialVersionUID = 0xDDC22E67DCC87E5CL;

    public MaybeCreate.Emitter(t t0) {
        super();
        this.downstream = t0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // v7.s, io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.s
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

    @Override  // v7.s
    public void onError(Throwable throwable0) {
        if(!this.tryOnError(throwable0)) {
            a.onError(throwable0);
        }
    }

    @Override  // v7.s
    public void onSuccess(Object object0) {
        Object object1 = this.get();
        DisposableHelper disposableHelper0 = DisposableHelper.DISPOSED;
        if(object1 != disposableHelper0) {
            b b0 = (b)this.getAndSet(disposableHelper0);
            if(b0 != disposableHelper0) {
                try {
                    if(object0 == null) {
                        NullPointerException nullPointerException0 = new NullPointerException("onSuccess called with null. Null values are generally not allowed in 2.x operators and sources.");
                        this.downstream.onError(nullPointerException0);
                    }
                    else {
                        this.downstream.onSuccess(object0);
                        goto label_15;
                    label_12:
                        if(b0 == null) {
                            throw throwable0;
                        }
                        goto label_13;
                    }
                    goto label_15;
                }
                catch(Throwable throwable0) {
                    goto label_12;
                }
            label_13:
                b0.dispose();
                throw throwable0;
            label_15:
                if(b0 != null) {
                    b0.dispose();
                }
            }
        }
    }

    @Override  // v7.s
    public void setCancellable(f f0) {
        this.setDisposable(new CancellableDisposable(f0));
    }

    @Override  // v7.s
    public void setDisposable(b b0) {
        DisposableHelper.set(this, b0);
    }

    @Override
    public String toString() {
        return MaybeCreate.Emitter.class.getSimpleName() + "{" + super.toString() + "}";
    }

    @Override  // v7.s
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

