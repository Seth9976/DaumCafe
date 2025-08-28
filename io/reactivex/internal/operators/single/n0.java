package io.reactivex.internal.operators.single;

import A7.o;
import v7.N;
import v7.Q;
import v7.U;

public final class n0 extends N {
    public final U b;
    public final o c;

    public n0(U u0, o o0) {
        super();
        this.b = u0;
        this.c = o0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleResumeNext.ResumeMainSingleObserver singleResumeNext$ResumeMainSingleObserver0 = new SingleResumeNext.ResumeMainSingleObserver(q0, this.c);
        this.b.subscribe(singleResumeNext$ResumeMainSingleObserver0);
    }
}

