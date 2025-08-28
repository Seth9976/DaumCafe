package io.reactivex.internal.operators.completable;

import v7.a;
import v7.d;

public final class g extends a {
    public final v7.g[] b;

    public g(v7.g[] arr_g) {
        super();
        this.b = arr_g;
    }

    @Override  // v7.a
    public void subscribeActual(d d0) {
        CompletableConcatArray.ConcatInnerObserver completableConcatArray$ConcatInnerObserver0 = new CompletableConcatArray.ConcatInnerObserver(d0, this.b);
        d0.onSubscribe(completableConcatArray$ConcatInnerObserver0.sd);
        completableConcatArray$ConcatInnerObserver0.next();
    }
}

