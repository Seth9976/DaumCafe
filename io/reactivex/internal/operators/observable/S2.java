package io.reactivex.internal.operators.observable;

import A7.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import v7.F;
import v7.N;
import v7.Q;

public final class s2 extends N {
    public final F b;
    public final Callable c;
    public final c d;

    public s2(F f0, Callable callable0, c c0) {
        super();
        this.b = f0;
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
        q2 q20 = new q2(q0, this.d, object0);
        this.b.subscribe(q20);
    }
}

