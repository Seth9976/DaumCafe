package io.reactivex.internal.operators.flowable;

import oe.c;
import v7.j;

public final class s0 extends a {
    public s0(j j0) {
        super(j0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        r0 r00 = new r0();  // 初始化器: Ljava/lang/Object;-><init>()V
        r00.b = c0;
        this.c.subscribe(r00);
    }
}

