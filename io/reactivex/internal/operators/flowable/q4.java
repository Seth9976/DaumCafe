package io.reactivex.internal.operators.flowable;

import A7.c;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Iterator;
import v7.j;

public final class q4 extends a {
    public final Iterable d;
    public final c e;

    public q4(j j0, Iterable iterable0, c c0) {
        super(j0);
        this.d = iterable0;
        this.e = c0;
    }

    @Override  // v7.j
    public void subscribeActual(oe.c c0) {
        Iterator iterator0;
        try {
            iterator0 = (Iterator)N.requireNonNull(this.d.iterator(), "The iterator returned by other is null");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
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
            EmptySubscription.error(throwable1, c0);
            return;
        }
    label_12:
        EmptySubscription.complete(c0);
        return;
    label_14:
        p4 p40 = new p4(c0, iterator0, this.e);
        this.c.subscribe(p40);
    }
}

