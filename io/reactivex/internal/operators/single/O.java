package io.reactivex.internal.operators.single;

import v7.N;
import v7.Q;
import v7.U;

public final class o extends N {
    public final U b;
    public final U c;

    public o(U u0, U u1) {
        super();
        this.b = u0;
        this.c = u1;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleDelayWithSingle.OtherObserver singleDelayWithSingle$OtherObserver0 = new SingleDelayWithSingle.OtherObserver(q0, this.b);
        this.c.subscribe(singleDelayWithSingle$OtherObserver0);
    }
}

