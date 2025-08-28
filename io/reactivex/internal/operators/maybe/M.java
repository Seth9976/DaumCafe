package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import v7.q;
import v7.t;
import v7.w;

public final class m extends q {
    public final Callable b;

    public m(Callable callable0) {
        super();
        this.b = callable0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        w w0;
        try {
            w0 = (w)N.requireNonNull(this.b.call(), "The maybeSupplier returned a null MaybeSource");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, t0);
            return;
        }
        ((q)w0).subscribe(t0);
    }
}

