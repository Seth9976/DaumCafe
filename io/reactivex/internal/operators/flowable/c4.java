package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import oe.c;
import v7.j;

public final class c4 extends a {
    public final Callable d;
    public final int e;

    public c4(j j0, Callable callable0, int v) {
        super(j0);
        this.d = callable0;
        this.e = v;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber flowableWindowBoundarySupplier$WindowBoundaryMainSubscriber0 = new FlowableWindowBoundarySupplier.WindowBoundaryMainSubscriber(c0, this.e, this.d);
        this.c.subscribe(flowableWindowBoundarySupplier$WindowBoundaryMainSubscriber0);
    }
}

