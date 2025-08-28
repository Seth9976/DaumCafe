package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import v7.q;
import v7.t;
import v7.w;

final class MaybeFlatMapNotification.FlatMapMaybeObserver extends AtomicReference implements b, t {
    final t downstream;
    final Callable onCompleteSupplier;
    final o onErrorMapper;
    final o onSuccessMapper;
    private static final long serialVersionUID = 0x3CB9C044FE24C252L;
    b upstream;

    public MaybeFlatMapNotification.FlatMapMaybeObserver(t t0, o o0, o o1, Callable callable0) {
        super();
        this.downstream = t0;
        this.onSuccessMapper = o0;
        this.onErrorMapper = o1;
        this.onCompleteSupplier = callable0;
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
        w w0;
        try {
            w0 = (w)N.requireNonNull(this.onCompleteSupplier.call(), "The onCompleteSupplier returned a null MaybeSource");
        }
        catch(Exception exception0) {
            c.throwIfFatal(exception0);
            this.downstream.onError(exception0);
            return;
        }
        ((q)w0).subscribe(new S(this));
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        w w0;
        try {
            w0 = (w)N.requireNonNull(this.onErrorMapper.apply(throwable0), "The onErrorMapper returned a null MaybeSource");
        }
        catch(Exception exception0) {
            c.throwIfFatal(exception0);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, exception0});
            this.downstream.onError(compositeException0);
            return;
        }
        ((q)w0).subscribe(new S(this));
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
            w0 = (w)N.requireNonNull(this.onSuccessMapper.apply(object0), "The onSuccessMapper returned a null MaybeSource");
        }
        catch(Exception exception0) {
            c.throwIfFatal(exception0);
            this.downstream.onError(exception0);
            return;
        }
        ((q)w0).subscribe(new S(this));
    }
}

