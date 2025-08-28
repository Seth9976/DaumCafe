package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.EmptySubscription;
import oe.c;
import v7.j;

public final class a2 extends j {
    public static final j INSTANCE;

    static {
        a2.INSTANCE = new a2();  // 初始化器: Lv7/j;-><init>()V
    }

    @Override  // v7.j
    public void subscribeActual(c c0) {
        c0.onSubscribe(EmptySubscription.INSTANCE);
    }
}

