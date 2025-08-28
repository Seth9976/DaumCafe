package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.d;
import v7.g;
import v7.t;

final class MaybeFlatMapCompletable.FlatMapCompletableObserver extends AtomicReference implements b, d, t {
    final d downstream;
    final o mapper;
    private static final long serialVersionUID = 0xE1C948C7933B35BBL;

    public MaybeFlatMapCompletable.FlatMapCompletableObserver(d d0, o o0) {
        super();
        this.downstream = d0;
        this.mapper = o0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t, v7.d
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.t, v7.d
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.t, v7.d
    public void onSubscribe(b b0) {
        DisposableHelper.replace(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        g g0;
        try {
            g0 = (g)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null CompletableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.onError(throwable0);
            return;
        }
        if(!this.isDisposed()) {
            g0.subscribe(this);
        }
    }
}

