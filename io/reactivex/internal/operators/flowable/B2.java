package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.L;
import v7.M;
import v7.j;

public final class b2 extends a {
    public final M d;
    public final boolean e;
    public final int f;

    public b2(j j0, M m0, boolean z, int v) {
        super(j0);
        this.d = m0;
        this.e = z;
        this.f = v;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        L l0 = this.d.createWorker();
        int v = this.f;
        boolean z = this.e;
        j j0 = this.c;
        if(c0 instanceof C7.a) {
            j0.subscribe(new FlowableObserveOn.ObserveOnConditionalSubscriber(((C7.a)c0), l0, z, v));
            return;
        }
        j0.subscribe(new FlowableObserveOn.ObserveOnSubscriber(c0, l0, z, v));
    }
}

