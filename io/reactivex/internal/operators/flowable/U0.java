package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Collection;
import java.util.concurrent.Callable;
import oe.c;
import v7.j;

public final class u0 extends a {
    public final o d;
    public final Callable e;

    public u0(j j0, o o0, Callable callable0) {
        super(j0);
        this.d = o0;
        this.e = callable0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        Collection collection0;
        try {
            collection0 = (Collection)N.requireNonNull(this.e.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
            return;
        }
        t0 t00 = new t0(c0, this.d, collection0);
        this.c.subscribe(t00);
    }
}

