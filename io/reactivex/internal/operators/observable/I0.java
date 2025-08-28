package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import v7.A;
import v7.F;
import v7.H;

public final class i0 extends A {
    public final Callable b;

    public i0(Callable callable0) {
        super();
        this.b = callable0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        F f0;
        try {
            f0 = (F)N.requireNonNull(this.b.call(), "null ObservableSource supplied");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        f0.subscribe(h0);
    }
}

