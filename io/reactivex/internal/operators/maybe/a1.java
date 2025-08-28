package io.reactivex.internal.operators.maybe;

import A7.g;
import A7.o;
import F7.a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import v7.q;
import v7.t;
import v7.w;

public final class a1 extends q {
    public final Callable b;
    public final o c;
    public final g d;
    public final boolean e;

    public a1(Callable callable0, o o0, g g0, boolean z) {
        super();
        this.b = callable0;
        this.c = o0;
        this.d = g0;
        this.e = z;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        w w0;
        Object object0;
        g g0;
        boolean z;
        try {
            z = this.e;
            g0 = this.d;
            object0 = this.b.call();
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, t0);
            return;
        }
        try {
            w0 = (w)N.requireNonNull(this.c.apply(object0), "The sourceSupplier returned a null MaybeSource");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            if(z) {
                try {
                    g0.accept(object0);
                }
                catch(Throwable throwable2) {
                    c.throwIfFatal(throwable2);
                    EmptyDisposable.error(new CompositeException(new Throwable[]{throwable1, throwable2}), t0);
                    return;
                }
            }
            EmptyDisposable.error(throwable1, t0);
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
        ((q)w0).subscribe(new MaybeUsing.UsingObserver(t0, object0, g0, z));
    }
}

