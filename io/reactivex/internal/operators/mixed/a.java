package io.reactivex.internal.operators.mixed;

import v7.A;
import v7.F;
import v7.H;
import v7.g;

public final class a extends A {
    public final g b;
    public final F c;

    public a(g g0, F f0) {
        super();
        this.b = g0;
        this.c = f0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        CompletableAndThenObservable.AndThenObservableObserver completableAndThenObservable$AndThenObservableObserver0 = new CompletableAndThenObservable.AndThenObservableObserver(h0, this.c);
        h0.onSubscribe(completableAndThenObservable$AndThenObservableObserver0);
        this.b.subscribe(completableAndThenObservable$AndThenObservableObserver0);
    }
}

