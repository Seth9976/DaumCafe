package io.reactivex.internal.operators.mixed;

import A7.o;
import oe.c;
import v7.j;

public final class h extends j {
    public final j c;
    public final o d;
    public final boolean e;

    public h(j j0, o o0, boolean z) {
        super();
        this.c = j0;
        this.d = o0;
        this.e = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber flowableSwitchMapMaybe$SwitchMapMaybeSubscriber0 = new FlowableSwitchMapMaybe.SwitchMapMaybeSubscriber(c0, this.d, this.e);
        this.c.subscribe(flowableSwitchMapMaybe$SwitchMapMaybeSubscriber0);
    }
}

