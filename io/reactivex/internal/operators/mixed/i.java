package io.reactivex.internal.operators.mixed;

import A7.o;
import oe.c;
import v7.j;

public final class i extends j {
    public final j c;
    public final o d;
    public final boolean e;

    public i(j j0, o o0, boolean z) {
        super();
        this.c = j0;
        this.d = o0;
        this.e = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableSwitchMapSingle.SwitchMapSingleSubscriber flowableSwitchMapSingle$SwitchMapSingleSubscriber0 = new FlowableSwitchMapSingle.SwitchMapSingleSubscriber(c0, this.d, this.e);
        this.c.subscribe(flowableSwitchMapSingle$SwitchMapSingleSubscriber0);
    }
}

