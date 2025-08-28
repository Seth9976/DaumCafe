package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import v7.a;
import v7.d;

public final class u extends a {
    public final Callable b;

    public u(Callable callable0) {
        super();
        this.b = callable0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        try {
            throwable0 = (Throwable)N.requireNonNull(this.b.call(), "The error returned is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
        }
        EmptyDisposable.error(throwable0, d0);
    }
}

