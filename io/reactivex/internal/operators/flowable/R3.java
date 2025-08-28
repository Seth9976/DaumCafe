package io.reactivex.internal.operators.flowable;

import A7.o;
import oe.c;
import v7.j;

public final class r3 extends a {
    public final o d;
    public final int e;
    public final boolean f;

    public r3(j j0, o o0, int v, boolean z) {
        super(j0);
        this.d = o0;
        this.e = v;
        this.f = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        j j0 = this.c;
        o o0 = this.d;
        if(T2.tryScalarXMapSubscribe(j0, c0, o0)) {
            return;
        }
        j0.subscribe(new FlowableSwitchMap.SwitchMapSubscriber(c0, o0, this.e, this.f));
    }
}

