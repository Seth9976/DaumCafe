package io.reactivex.internal.operators.flowable;

import A7.g;
import java.util.concurrent.atomic.AtomicInteger;
import oe.c;
import v7.j;
import z7.a;

public final class s extends j {
    public final a c;
    public final int d;
    public final g e;
    public final AtomicInteger f;

    public s(a a0, int v, g g0) {
        super();
        this.c = a0;
        this.d = v;
        this.e = g0;
        this.f = new AtomicInteger();
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        a a0 = this.c;
        a0.subscribe(c0);
        if(this.f.incrementAndGet() == this.d) {
            a0.connect(this.e);
        }
    }
}

