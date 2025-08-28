package io.reactivex.internal.operators.flowable;

import C7.a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Iterator;
import oe.c;
import v7.j;

public final class b1 extends j {
    public final Iterable c;

    public b1(Iterable iterable0) {
        super();
        this.c = iterable0;
    }

    public static void subscribe(c c0, Iterator iterator0) {
        try {
            if(!iterator0.hasNext()) {
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
            return;
        }
    label_6:
        EmptySubscription.complete(c0);
        return;
    label_8:
        if(c0 instanceof a) {
            c0.onSubscribe(new FlowableFromIterable.IteratorConditionalSubscription(((a)c0), iterator0));
            return;
        }
        c0.onSubscribe(new FlowableFromIterable.IteratorSubscription(c0, iterator0));
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        Iterator iterator0;
        try {
            iterator0 = this.c.iterator();
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
            return;
        }
        b1.subscribe(c0, iterator0);
    }
}

