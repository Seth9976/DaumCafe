package io.reactivex.internal.operators.completable;

import oe.b;
import v7.a;
import v7.d;

public final class f extends a {
    public final b b;
    public final int c;

    public f(b b0, int v) {
        super();
        this.b = b0;
        this.c = v;
    }

    @Override  // v7.a
    public void subscribeActual(d d0) {
        CompletableConcat.CompletableConcatSubscriber completableConcat$CompletableConcatSubscriber0 = new CompletableConcat.CompletableConcatSubscriber(d0, this.c);
        this.b.subscribe(completableConcat$CompletableConcatSubscriber0);
    }
}

