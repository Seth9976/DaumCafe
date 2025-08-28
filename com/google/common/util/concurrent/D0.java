package com.google.common.util.concurrent;

import com.google.common.collect.ImmutableList;
import java.util.concurrent.Executor;

public final class d0 extends t0 {
    public final x0 e;
    public final x0 f;

    public d0(x0 x00, x0 x01) {
        super(ImmutableList.of(x00, x01), true);
        this.e = x00;
        this.f = x01;
    }

    public x0 call(c0 c00, Executor executor0) {
        return this.call(new Z(this), executor0);
    }

    public x0 callAsync(b0 b00, Executor executor0) {
        return this.callAsync(new a0(this), executor0);
    }
}

