package io.reactivex.internal.operators.mixed;

import A7.o;
import v7.A;
import v7.H;
import v7.q;
import v7.w;

public final class k extends A {
    public final w b;
    public final o c;

    public k(w w0, o o0) {
        super();
        this.b = w0;
        this.c = o0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        MaybeFlatMapObservable.FlatMapObserver maybeFlatMapObservable$FlatMapObserver0 = new MaybeFlatMapObservable.FlatMapObserver(h0, this.c);
        h0.onSubscribe(maybeFlatMapObservable$FlatMapObserver0);
        ((q)this.b).subscribe(maybeFlatMapObservable$FlatMapObserver0);
    }
}

