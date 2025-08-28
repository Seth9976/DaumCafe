package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import oe.b;
import oe.c;
import v7.j;

public final class i0 extends j {
    public final Callable c;

    public i0(Callable callable0) {
        super();
        this.c = callable0;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        b b0;
        try {
            b0 = (b)N.requireNonNull(this.c.call(), "The publisher supplied is null");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
            return;
        }
        b0.subscribe(c0);
    }
}

