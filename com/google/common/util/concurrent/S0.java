package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.Executor;

public final class s0 extends t0 {
    public final x0 e;
    public final x0 f;
    public final x0 g;
    public final x0 h;
    public final x0 i;

    public s0(x0 x00, x0 x01, x0 x02, x0 x03, x0 x04) {
        super(ImmutableList.of(x00, x01, x02, x03, x04), true);
        this.e = x00;
        this.f = x01;
        this.g = x02;
        this.h = x03;
        this.i = x04;
    }

    public x0 call(r0 r00, Executor executor0) {
        return this.call(new o0(this), executor0);
    }

    public x0 callAsync(q0 q00, Executor executor0) {
        return this.callAsync(new p0(this), executor0);
    }
}

