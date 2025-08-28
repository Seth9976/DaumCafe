package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;
import v7.q;
import v7.t;
import v7.w;

final class MaybeFlatten.FlatMapMaybeObserver extends AtomicReference implements b, t {
    final t downstream;
    final o mapper;
    private static final long serialVersionUID = 0x3CB9C044FE24C252L;
    b upstream;

    public MaybeFlatten.FlatMapMaybeObserver(t t0, o o0) {
        super();
        this.downstream = t0;
        this.mapper = o0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
        this.upstream.dispose();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return DisposableHelper.isDisposed(((b)this.get()));
    }

    @Override  // v7.t
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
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
        w w0;
        try {
            w0 = (w)N.requireNonNull(this.mapper.apply(object0), "The mapper returned a null MaybeSource");
        }
        catch(Exception exception0) {
            c.throwIfFatal(exception0);
            this.downstream.onError(exception0);
            return;
        }
        if(!this.isDisposed()) {
            ((q)w0).subscribe(new Y(this));
        }
    }
}

