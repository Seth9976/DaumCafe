package io.reactivex.internal.operators.single;

import oe.c;
import v7.U;
import v7.j;

public final class s0 extends j {
    public final U c;

    public s0(U u0) {
        super();
        this.c = u0;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        SingleToFlowable.SingleToFlowableObserver singleToFlowable$SingleToFlowableObserver0 = new SingleToFlowable.SingleToFlowableObserver(c0);
        this.c.subscribe(singleToFlowable$SingleToFlowableObserver0);
    }
}

