package io.reactivex.internal.operators.flowable;

import A7.c;
import A7.g;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import v7.j;

public final class f1 extends j {
    public final Callable c;
    public final c d;
    public final g e;

    public f1(Callable callable0, c c0, g g0) {
        super();
        this.c = callable0;
        this.d = c0;
        this.e = g0;
    }

    @Override  // v7.j
    public void subscribeActual(oe.c c0) {
        Object object0;
        try {
            object0 = this.c.call();
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
            return;
        }
        c0.onSubscribe(new FlowableGenerate.GeneratorSubscription(c0, this.d, this.e, object0));
    }
}

