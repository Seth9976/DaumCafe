package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.L;
import v7.M;
import v7.j;

public final class o3 extends a {
    public final M d;
    public final boolean e;

    public o3(j j0, M m0, boolean z) {
        super(j0);
        this.d = m0;
        this.e = z;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        L l0 = this.d.createWorker();
        FlowableSubscribeOn.SubscribeOnSubscriber flowableSubscribeOn$SubscribeOnSubscriber0 = new FlowableSubscribeOn.SubscribeOnSubscriber(c0, l0, this.c, this.e);
        c0.onSubscribe(flowableSubscribeOn$SubscribeOnSubscriber0);
        l0.schedule(flowableSubscribeOn$SubscribeOnSubscriber0);
    }
}

