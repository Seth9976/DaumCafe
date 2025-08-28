package io.reactivex.internal.operators.flowable;

import C7.a;
import oe.c;
import v7.j;

public final class r2 extends j {
    public final int c;
    public final int d;

    public r2(int v, int v1) {
        super();
        this.c = v;
        this.d = v + v1;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        int v = this.d;
        int v1 = this.c;
        if(c0 instanceof a) {
            c0.onSubscribe(new FlowableRange.RangeConditionalSubscription(((a)c0), v1, v));
            return;
        }
        c0.onSubscribe(new FlowableRange.RangeSubscription(c0, v1, v));
    }
}

