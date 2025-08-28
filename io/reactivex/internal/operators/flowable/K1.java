package io.reactivex.internal.operators.flowable;

import A7.c;
import A7.o;
import oe.b;
import v7.j;

public final class k1 extends a {
    public final b d;
    public final o e;
    public final o f;
    public final c g;

    public k1(j j0, b b0, o o0, o o1, c c0) {
        super(j0);
        this.d = b0;
        this.e = o0;
        this.f = o1;
        this.g = c0;
    }

    @Override  // v7.j
    public final void subscribeActual(oe.c c0) {
        FlowableGroupJoin.GroupJoinSubscription flowableGroupJoin$GroupJoinSubscription0 = new FlowableGroupJoin.GroupJoinSubscription(c0, this.e, this.f, this.g);
        c0.onSubscribe(flowableGroupJoin$GroupJoinSubscription0);
        FlowableGroupJoin.LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber0 = new FlowableGroupJoin.LeftRightSubscriber(flowableGroupJoin$GroupJoinSubscription0, true);
        flowableGroupJoin$GroupJoinSubscription0.disposables.add(flowableGroupJoin$LeftRightSubscriber0);
        FlowableGroupJoin.LeftRightSubscriber flowableGroupJoin$LeftRightSubscriber1 = new FlowableGroupJoin.LeftRightSubscriber(flowableGroupJoin$GroupJoinSubscription0, false);
        flowableGroupJoin$GroupJoinSubscription0.disposables.add(flowableGroupJoin$LeftRightSubscriber1);
        this.c.subscribe(flowableGroupJoin$LeftRightSubscriber0);
        this.d.subscribe(flowableGroupJoin$LeftRightSubscriber1);
    }
}

