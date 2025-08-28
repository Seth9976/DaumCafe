package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import oe.c;
import v7.j;

public final class v extends a {
    public final int d;
    public final int e;
    public final Callable f;

    public v(j j0, int v, int v1, Callable callable0) {
        super(j0);
        this.d = v;
        this.e = v1;
        this.f = callable0;
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        Callable callable0 = this.f;
        j j0 = this.c;
        int v = this.d;
        int v1 = this.e;
        if(v == v1) {
            j0.subscribe(new u(c0, v, callable0));
            return;
        }
        if(v1 > v) {
            j0.subscribe(new FlowableBuffer.PublisherBufferSkipSubscriber(c0, v, v1, callable0));
            return;
        }
        j0.subscribe(new FlowableBuffer.PublisherBufferOverlappingSubscriber(c0, v, v1, callable0));
    }
}

