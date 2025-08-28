package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.Collection;
import java.util.concurrent.Callable;
import v7.F;
import v7.H;

public final class w0 extends a {
    public final o c;
    public final Callable d;

    public w0(F f0, o o0, Callable callable0) {
        super(f0);
        this.c = o0;
        this.d = callable0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        Collection collection0;
        try {
            collection0 = (Collection)N.requireNonNull(this.d.call(), "The collectionSupplier returned a null collection. Null values are generally not allowed in 2.x operators and sources.");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        v0 v00 = new v0(h0, this.c, collection0);
        this.b.subscribe(v00);
    }
}

