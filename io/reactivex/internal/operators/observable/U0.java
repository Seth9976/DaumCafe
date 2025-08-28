package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;

public final class u0 extends a {
    public u0(F f0) {
        super(f0);
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        t0 t00 = new t0();  // 初始化器: Ljava/lang/Object;-><init>()V
        t00.b = h0;
        this.b.subscribe(t00);
    }
}

