package io.reactivex.internal.operators.maybe;

import v7.q;
import v7.t;
import v7.w;

public final class v extends a {
    public v(w w0) {
        super(w0);
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        u u0 = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
        u0.b = t0;
        ((q)this.b).subscribe(u0);
    }
}

