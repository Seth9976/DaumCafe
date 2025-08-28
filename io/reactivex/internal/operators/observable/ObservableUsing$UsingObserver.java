package io.reactivex.internal.operators.observable;

import A7.g;
import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.H;

final class ObservableUsing.UsingObserver extends AtomicBoolean implements b, H {
    final g disposer;
    final H downstream;
    final boolean eager;
    final Object resource;
    private static final long serialVersionUID = 0x51F0E7A17ED319A6L;
    b upstream;

    public ObservableUsing.UsingObserver(H h0, Object object0, g g0, boolean z) {
        super();
        this.downstream = h0;
        this.resource = object0;
        this.disposer = g0;
        this.eager = z;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.disposeAfter();
        this.upstream.dispose();
    }

    public void disposeAfter() {
        if(this.compareAndSet(false, true)) {
            try {
                this.disposer.accept(this.resource);
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                a.onError(throwable0);
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get();
    }

    @Override  // v7.H
    public void onComplete() {
        if(this.eager) {
            if(this.compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                }
                catch(Throwable throwable0) {
                    c.throwIfFatal(throwable0);
                    this.downstream.onError(throwable0);
                    return;
                }
            }
            this.upstream.dispose();
            this.downstream.onComplete();
            return;
        }
        this.downstream.onComplete();
        this.upstream.dispose();
        this.disposeAfter();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(this.eager) {
            if(this.compareAndSet(false, true)) {
                try {
                    this.disposer.accept(this.resource);
                }
                catch(Throwable throwable1) {
                    c.throwIfFatal(throwable1);
                    throwable0 = new CompositeException(new Throwable[]{throwable0, throwable1});
                }
            }
            this.upstream.dispose();
            this.downstream.onError(throwable0);
            return;
        }
        this.downstream.onError(throwable0);
        this.upstream.dispose();
        this.disposeAfter();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }
}

