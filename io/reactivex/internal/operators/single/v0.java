package io.reactivex.internal.operators.single;

import A7.g;
import A7.o;
import F7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import v7.N;
import v7.Q;
import v7.U;

public final class v0 extends N {
    public final Callable b;
    public final o c;
    public final g d;
    public final boolean e;

    public v0(Callable callable0, o o0, g g0, boolean z) {
        super();
        this.b = callable0;
        this.c = o0;
        this.d = g0;
        this.e = z;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        U u0;
        Object object0;
        boolean z;
        g g0;
        try {
            g0 = this.d;
            z = this.e;
            object0 = this.b.call();
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, q0);
            return;
        }
        try {
            u0 = (U)io.reactivex.internal.functions.N.requireNonNull(this.c.apply(object0), "The singleFunction returned a null SingleSource");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            if(z) {
                try {
                    g0.accept(object0);
                }
                catch(Throwable throwable2) {
                    c.throwIfFatal(throwable2);
                    throwable1 = new CompositeException(new Throwable[]{throwable1, throwable2});
                }
            }
            EmptyDisposable.error(throwable1, q0);
            if(!z) {
                try {
                    g0.accept(object0);
                    return;
                }
                catch(Throwable throwable3) {
                    c.throwIfFatal(throwable3);
                    a.onError(throwable3);
                }
            }
            return;
        }
        u0.subscribe(new SingleUsing.UsingSingleObserver(q0, object0, z, g0));
    }
}

