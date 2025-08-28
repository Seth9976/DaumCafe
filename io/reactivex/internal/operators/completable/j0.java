package io.reactivex.internal.operators.completable;

import A7.g;
import A7.o;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.concurrent.Callable;
import v7.a;
import v7.d;

public final class j0 extends a {
    public final Callable b;
    public final o c;
    public final g d;
    public final boolean e;

    public j0(Callable callable0, o o0, g g0, boolean z) {
        super();
        this.b = callable0;
        this.c = o0;
        this.d = g0;
        this.e = z;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        v7.g g1;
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
            EmptyDisposable.error(throwable0, d0);
            return;
        }
        try {
            g1 = (v7.g)N.requireNonNull(this.c.apply(object0), "The completableFunction returned a null CompletableSource");
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            if(z) {
                try {
                    g0.accept(object0);
                }
                catch(Throwable throwable2) {
                    c.throwIfFatal(throwable2);
                    EmptyDisposable.error(new CompositeException(new Throwable[]{throwable1, throwable2}), d0);
                    return;
                }
            }
            EmptyDisposable.error(throwable1, d0);
            if(!z) {
                try {
                    g0.accept(object0);
                    return;
                }
                catch(Throwable throwable3) {
                    c.throwIfFatal(throwable3);
                    F7.a.onError(throwable3);
                }
            }
            return;
        }
        g1.subscribe(new CompletableUsing.UsingObserver(d0, object0, g0, z));
    }
}

