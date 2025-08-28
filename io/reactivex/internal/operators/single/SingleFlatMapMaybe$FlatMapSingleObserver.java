package io.reactivex.internal.operators.single;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.Q;
import v7.q;
import v7.t;
import v7.w;

final class SingleFlatMapMaybe.FlatMapSingleObserver extends AtomicReference implements b, Q {
    final t downstream;
    final o mapper;
    private static final long serialVersionUID = 0xAEE6CCD3A3B7CB6AL;

    public SingleFlatMapMaybe.FlatMapSingleObserver(t t0, o o0) {
        super();
        this.downstream = t0;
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

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.setOnce(this, b0)) {
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        w w0;
        try {
            w0 = (w)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.onError(throwable0);
            return;
        }
        if(!this.isDisposed()) {
            ((q)w0).subscribe(new S(this, this.downstream));
        }
    }
}

