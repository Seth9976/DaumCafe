package io.reactivex.internal.operators.maybe;

import A7.g;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeUsing.UsingObserver extends AtomicReference implements b, t {
    final g disposer;
    final t downstream;
    final boolean eager;
    private static final long serialVersionUID = 0xF6A408A287304F11L;
    b upstream;

    public MaybeUsing.UsingObserver(t t0, Object object0, g g0, boolean z) {
        super(object0);
        this.downstream = t0;
        this.disposer = g0;
        this.eager = z;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.upstream.dispose();
        this.upstream = DisposableHelper.DISPOSED;
        this.disposeResourceAfter();
    }

    public void disposeResourceAfter() {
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

    @Override  // v7.t
    public void onComplete() {
        this.upstream = DisposableHelper.DISPOSED;
        if(this.eager) {
            Object object0 = this.getAndSet(this);
            if(object0 != this) {
                try {
                    this.disposer.accept(object0);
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
        this.downstream.onComplete();
        if(!this.eager) {
            this.disposeResourceAfter();
        }
    }

    @Override  // v7.t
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
            this.disposeResourceAfter();
        }
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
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
            this.disposeResourceAfter();
        }
    }
}

