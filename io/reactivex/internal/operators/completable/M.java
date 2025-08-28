package io.reactivex.internal.operators.completable;

import v7.a;
import v7.d;
import v7.g;

public final class m extends a {
    public final g b;

    public m(g g0) {
        super();
        this.b = g0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        l l0 = new l();  // 初始化器: Ljava/lang/Object;-><init>()V
        l0.b = d0;
        this.b.subscribe(l0);
    }
}

