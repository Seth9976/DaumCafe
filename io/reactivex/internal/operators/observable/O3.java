package io.reactivex.internal.operators.observable;

import A7.o;
import v7.F;
import v7.H;

public final class o3 extends a {
    public final o c;
    public final int d;
    public final boolean e;

    public o3(F f0, o o0, int v, boolean z) {
        super(f0);
        this.c = o0;
        this.d = v;
        this.e = z;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        F f0 = this.b;
        o o0 = this.c;
        if(N2.tryScalarXMapSubscribe(f0, h0, o0)) {
            return;
        }
        f0.subscribe(new ObservableSwitchMap.SwitchMapObserver(h0, o0, this.d, this.e));
    }
}

