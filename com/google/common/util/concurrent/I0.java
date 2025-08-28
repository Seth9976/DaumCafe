package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.Executor;

public final class i0 extends t0 {
    public final x0 e;
    public final x0 f;
    public final x0 g;

    public i0(x0 x00, x0 x01, x0 x02) {
        super(ImmutableList.of(x00, x01, x02), true);
        this.e = x00;
        this.f = x01;
        this.g = x02;
    }

    public x0 call(h0 h00, Executor executor0) {
        return this.call(new e0(this), executor0);
    }

    public x0 callAsync(g0 g00, Executor executor0) {
        return this.callAsync(new f0(this), executor0);
    }
}

