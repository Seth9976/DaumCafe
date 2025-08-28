package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;
import v7.U;
import v7.t;

final class MaybeFlatMapSingle.FlatMapMaybeObserver extends AtomicReference implements b, t {
    final Q downstream;
    final o mapper;
    private static final long serialVersionUID = 0x42FF881892D3C404L;

    public MaybeFlatMapSingle.FlatMapMaybeObserver(Q q0, o o0) {
        super();
        this.downstream = q0;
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

    @Override  // v7.t
    public void onComplete() {
        NoSuchElementException noSuchElementException0 = new NoSuchElementException();
        this.downstream.onError(noSuchElementException0);
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        U u0;
        try {
            u0 = (U)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null SingleSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.onError(throwable0);
            return;
        }
        if(!this.isDisposed()) {
            u0.subscribe(new io.reactivex.internal.operators.maybe.U(this, this.downstream));
        }
    }
}

