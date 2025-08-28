package io.reactivex.internal.operators.single;

import v7.N;
import v7.Q;
import v7.U;

public final class s extends N {
    public final U b;

    public s(U u0) {
        super();
        this.b = u0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        r r0 = new r();  // 初始化器: Ljava/lang/Object;-><init>()V
        r0.b = q0;
        this.b.subscribe(r0);
    }
}

