package io.reactivex.internal.operators.mixed;

import A7.o;
import v7.A;
import v7.H;
import v7.U;

public final class t extends A {
    public final U b;
    public final o c;

    public t(U u0, o o0) {
        super();
        this.b = u0;
        this.c = o0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        SingleFlatMapObservable.FlatMapObserver singleFlatMapObservable$FlatMapObserver0 = new SingleFlatMapObservable.FlatMapObserver(h0, this.c);
        h0.onSubscribe(singleFlatMapObservable$FlatMapObserver0);
        this.b.subscribe(singleFlatMapObservable$FlatMapObserver0);
    }
}

