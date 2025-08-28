package io.reactivex.internal.operators.flowable;

import C7.a;
import oe.c;
import v7.j;

public final class s2 extends j {
    public final long c;
    public final long d;

    public s2(long v, long v1) {
        super();
        this.c = v;
        this.d = v + v1;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        if(c0 instanceof a) {
            c0.onSubscribe(new FlowableRangeLong.RangeConditionalSubscription(((a)c0), this.c, this.d));
            return;
        }
        c0.onSubscribe(new FlowableRangeLong.RangeSubscription(c0, this.c, this.d));
    }
}

