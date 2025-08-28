package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import java.util.Iterator;
import v7.a;
import v7.d;

public final class h extends a {
    public final Iterable b;

    public h(Iterable iterable0) {
        super();
        this.b = iterable0;
    }

    @Override  // v7.a
    public void subscribeActual(d d0) {
        Iterator iterator0;
        try {
            iterator0 = (Iterator)N.requireNonNull(this.b.iterator(), "The iterator returned is null");
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, d0);
            return;
        }
        CompletableConcatIterable.ConcatInnerObserver completableConcatIterable$ConcatInnerObserver0 = new CompletableConcatIterable.ConcatInnerObserver(d0, iterator0);
        d0.onSubscribe(completableConcatIterable$ConcatInnerObserver0.sd);
        completableConcatIterable$ConcatInnerObserver0.next();
    }
}

