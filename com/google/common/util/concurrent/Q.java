package com.google.common.util.concurrent;

public final class q {
    public volatile Thread a;
    public volatile q b;
    public static final q c;

    static {
        q.c = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public q() {
        super();
        r.g.Y(this, Thread.currentThread());
    }
}

