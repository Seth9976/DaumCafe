package io.reactivex.internal.operators.flowable;

import A7.o;
import java.util.concurrent.Callable;
import oe.b;
import oe.c;
import v7.j;

public final class w extends a {
    public final Callable d;
    public final b e;
    public final o f;

    public w(j j0, b b0, o o0, Callable callable0) {
        super(j0);
        this.e = b0;
        this.f = o0;
        this.d = callable0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        FlowableBufferBoundary.BufferBoundarySubscriber flowableBufferBoundary$BufferBoundarySubscriber0 = new FlowableBufferBoundary.BufferBoundarySubscriber(c0, this.e, this.f, this.d);
        c0.onSubscribe(flowableBufferBoundary$BufferBoundarySubscriber0);
        this.c.subscribe(flowableBufferBoundary$BufferBoundarySubscriber0);
    }
}

