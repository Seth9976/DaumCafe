package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import v7.N;
import v7.Q;
import v7.U;

public final class g extends N {
    public final Callable b;

    public g(Callable callable0) {
        super();
        this.b = callable0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        U u0;
        try {
            u0 = (U)io.reactivex.internal.functions.N.requireNonNull(this.b.call(), "The singleSupplier returned a null SingleSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, q0);
            return;
        }
        u0.subscribe(q0);
    }
}

