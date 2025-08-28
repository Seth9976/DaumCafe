package io.reactivex.internal.operators.observable;

import io.reactivex.internal.disposables.ArrayCompositeDisposable;
import io.reactivex.observers.g;
import v7.F;
import v7.H;

public final class h3 extends a {
    public final F c;

    public h3(F f0, F f1) {
        super(f0);
        this.c = f1;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        g g0 = new g(h0);
        ArrayCompositeDisposable arrayCompositeDisposable0 = new ArrayCompositeDisposable(2);
        g0.onSubscribe(arrayCompositeDisposable0);
        g3 g30 = new g3(g0, arrayCompositeDisposable0);
        f3 f30 = new f3(arrayCompositeDisposable0, g30, g0);
        this.c.subscribe(f30);
        this.b.subscribe(g30);
    }
}

