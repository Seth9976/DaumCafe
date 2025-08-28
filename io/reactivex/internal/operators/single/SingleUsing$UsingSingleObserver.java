package io.reactivex.internal.operators.single;

import A7.g;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;

final class SingleUsing.UsingSingleObserver extends AtomicReference implements b, Q {
    final g disposer;
    final Q downstream;
    final boolean eager;
    private static final long serialVersionUID = 0xB6029F1E23D784A1L;
    b upstream;

    public SingleUsing.UsingSingleObserver(Q q0, Object object0, boolean z, g g0) {
        super(object0);
        this.downstream = q0;
        this.eager = z;
        this.disposer = g0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
        this.disposeAfter();
    }

    public void disposeAfter() {
        Object object0 = this.getAndSet(this);
        if(object0 != this) {
            try {
                this.disposer.accept(object0);
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                a.onError(throwable0);
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.upstream.isDisposed();
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.upstream = DisposableHelper.DISPOSED;
        if(this.eager) {
            Object object0 = this.getAndSet(this);
            if(object0 != this) {
                try {
                    this.disposer.accept(object0);
                }
                catch(Throwable throwable1) {
                    c.throwIfFatal(throwable1);
                    throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                }
                goto label_11;
            }
            return;
        }
    label_11:
        this.downstream.onError(throwable0);
        if(!this.eager) {
            this.disposeAfter();
        }
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.upstream = DisposableHelper.DISPOSED;
        if(this.eager) {
            Object object1 = this.getAndSet(this);
            if(object1 != this) {
                try {
                    this.disposer.accept(object1);
                    goto label_10;
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.downstream.onError(throwable0);
                }
            }
            return;
        }
    label_10:
        this.downstream.onSuccess(object0);
        if(!this.eager) {
            this.disposeAfter();
        }
    }
}

