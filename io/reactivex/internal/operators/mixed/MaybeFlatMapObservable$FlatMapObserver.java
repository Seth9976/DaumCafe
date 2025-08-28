package io.reactivex.internal.operators.mixed;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.F;
import v7.H;
import v7.t;

final class MaybeFlatMapObservable.FlatMapObserver extends AtomicReference implements b, H, t {
    final H downstream;
    final o mapper;
    private static final long serialVersionUID = 0x83D160F5B9057B50L;

    public MaybeFlatMapObservable.FlatMapObserver(H h0, o o0) {
        super();
        this.downstream = h0;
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

    @Override  // v7.H, v7.t
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.H, v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H, v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.replace(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        F f0;
        try {
            f0 = (F)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null Publisher");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
        f0.subscribe(this);
    }
}

