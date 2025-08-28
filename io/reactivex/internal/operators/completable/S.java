package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.EmptyDisposable;
import v7.a;
import v7.d;

public final class s extends a {
    public static final a INSTANCE;

    static {
        s.INSTANCE = new s();  // 初始化器: Lv7/a;-><init>()V
    }

    @Override  // v7.a
    public void subscribeActual(d d0) {
        EmptyDisposable.complete(d0);
    }
}

