package io.reactivex.internal.operators.single;

import io.reactivex.internal.disposables.EmptyDisposable;
import v7.N;
import v7.Q;

public final class j0 extends N {
    public static final N INSTANCE;

    static {
        j0.INSTANCE = new j0();  // 初始化器: Lv7/N;-><init>()V
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        q0.onSubscribe(EmptyDisposable.NEVER);
    }
}

