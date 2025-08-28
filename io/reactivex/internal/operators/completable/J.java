package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import v7.a;
import v7.d;
import v7.g;

public final class j extends a {
    public final Callable b;

    public j(Callable callable0) {
        super();
        this.b = callable0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        g g0;
        try {
            g0 = (g)N.requireNonNull(this.b.call(), "The completableSupplier returned a null CompletableSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, d0);
            return;
        }
        g0.subscribe(d0);
    }
}

