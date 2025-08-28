package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.Iterator;
import oe.c;
import v7.j;

public final class g extends j {
    public final Iterable c;

    public g(Iterable iterable0) {
        super();
        this.c = iterable0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        Iterator iterator0;
        try {
            iterator0 = (Iterator)N.requireNonNull(this.c.iterator(), "The sources Iterable returned a null Iterator");
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            EmptySubscription.error(throwable0, c0);
            return;
        }
        MaybeConcatIterable.ConcatMaybeObserver maybeConcatIterable$ConcatMaybeObserver0 = new MaybeConcatIterable.ConcatMaybeObserver(c0, iterator0);
        c0.onSubscribe(maybeConcatIterable$ConcatMaybeObserver0);
        maybeConcatIterable$ConcatMaybeObserver0.drain();
    }
}

