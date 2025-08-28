package io.reactivex.internal.operators.mixed;

import A7.o;
import io.reactivex.internal.util.ErrorMode;
import oe.c;
import v7.j;

public final class e extends j {
    public final j c;
    public final o d;
    public final ErrorMode e;
    public final int f;

    public e(j j0, o o0, ErrorMode errorMode0, int v) {
        super();
        this.c = j0;
        this.d = o0;
        this.e = errorMode0;
        this.f = v;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableConcatMapSingle.ConcatMapSingleSubscriber flowableConcatMapSingle$ConcatMapSingleSubscriber0 = new FlowableConcatMapSingle.ConcatMapSingleSubscriber(c0, this.d, this.f, this.e);
        this.c.subscribe(flowableConcatMapSingle$ConcatMapSingleSubscriber0);
    }
}

