package io.reactivex.internal.operators.flowable;

import A7.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import oe.b;
import v7.N;
import v7.Q;

public final class y2 extends N {
    public final b b;
    public final Callable c;
    public final c d;

    public y2(b b0, Callable callable0, c c0) {
        super();
        this.b = b0;
        this.c = callable0;
        this.d = c0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        Object object0;
        try {
            object0 = io.reactivex.internal.functions.N.requireNonNull(this.c.call(), "The seedSupplier returned a null value");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, q0);
            return;
        }
        w2 w20 = new w2(q0, this.d, object0);
        this.b.subscribe(w20);
    }
}

