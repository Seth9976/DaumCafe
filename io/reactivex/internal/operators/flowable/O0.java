package io.reactivex.internal.operators.flowable;

import oe.b;
import oe.c;
import v7.j;

public final class o0 extends j {
    public final b c;
    public final b d;

    public o0(b b0, b b1) {
        super();
        this.c = b0;
        this.d = b1;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        FlowableDelaySubscriptionOther.MainSubscriber flowableDelaySubscriptionOther$MainSubscriber0 = new FlowableDelaySubscriptionOther.MainSubscriber(c0, this.c);
        c0.onSubscribe(flowableDelaySubscriptionOther$MainSubscriber0);
        this.d.subscribe(flowableDelaySubscriptionOther$MainSubscriber0.other);
    }
}

