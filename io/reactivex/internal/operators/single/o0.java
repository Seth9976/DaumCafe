package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import v7.M;
import v7.N;
import v7.Q;
import v7.U;

public final class o0 extends N {
    public final U b;
    public final M c;

    public o0(U u0, M m0) {
        super();
        this.b = u0;
        this.c = m0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleSubscribeOn.SubscribeOnObserver singleSubscribeOn$SubscribeOnObserver0 = new SingleSubscribeOn.SubscribeOnObserver(q0, this.b);
        q0.onSubscribe(singleSubscribeOn$SubscribeOnObserver0);
        b b0 = this.c.scheduleDirect(singleSubscribeOn$SubscribeOnObserver0);
        singleSubscribeOn$SubscribeOnObserver0.task.replace(b0);
    }
}

