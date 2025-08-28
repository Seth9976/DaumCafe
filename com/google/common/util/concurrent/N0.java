package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.Executor;

public final class n0 extends t0 {
    public final x0 e;
    public final x0 f;
    public final x0 g;
    public final x0 h;

    public n0(x0 x00, x0 x01, x0 x02, x0 x03) {
        super(ImmutableList.of(x00, x01, x02, x03), true);
        this.e = x00;
        this.f = x01;
        this.g = x02;
        this.h = x03;
    }

    public x0 call(m0 m00, Executor executor0) {
        return this.call(new j0(this), executor0);
    }

    public x0 callAsync(l0 l00, Executor executor0) {
        return this.callAsync(new k0(this), executor0);
    }
}

