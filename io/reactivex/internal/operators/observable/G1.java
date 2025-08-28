package io.reactivex.internal.operators.observable;

import A7.c;
import A7.g;
import io.reactivex.internal.disposables.EmptyDisposable;
import java.util.concurrent.Callable;
import v7.A;
import v7.H;

public final class g1 extends A {
    public final Callable b;
    public final c c;
    public final g d;

    public g1(Callable callable0, c c0, g g0) {
        super();
        this.b = callable0;
        this.c = c0;
        this.d = g0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        Object object0;
        try {
            object0 = this.b.call();
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, h0);
            return;
        }
        f1 f10 = new f1(h0, this.c, this.d, object0);
        h0.onSubscribe(f10);
        f10.run();
    }
}

