package io.reactivex.internal.operators.observable;

import A7.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.Iterator;
import v7.A;
import v7.H;

public final class q4 extends A {
    public final A b;
    public final Iterable c;
    public final c d;

    public q4(A a0, Iterable iterable0, c c0) {
        super();
        this.b = a0;
        this.c = iterable0;
        this.d = c0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        Iterator iterator0;
        try {
            iterator0 = (Iterator)N.requireNonNull(this.c.iterator(), "The iterator returned by other is null");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        try {
            if(!iterator0.hasNext()) {
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable1) {
            io.reactivex.exceptions.c.throwIfFatal(throwable1);
            EmptyDisposable.error(throwable1, h0);
            return;
        }
    label_12:
        EmptyDisposable.complete(h0);
        return;
    label_14:
        p4 p40 = new p4(h0, iterator0, this.d);
        this.b.subscribe(p40);
    }
}

