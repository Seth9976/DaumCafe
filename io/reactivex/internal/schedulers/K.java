package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import io.reactivex.disposables.c;
import java.util.concurrent.TimeUnit;
import v7.L;
import v7.M;

public final class k extends M {
    public static final M INSTANCE;
    public static final j d;
    public static final b e;

    static {
        k.INSTANCE = new k();  // 初始化器: Lv7/M;-><init>()V
        k.d = new j();  // 初始化器: Lv7/L;-><init>()V
        b b0 = c.empty();
        k.e = b0;
        b0.dispose();
    }

    @Override  // v7.M
    public L createWorker() {
        return k.d;
    }

    @Override  // v7.M
    public b scheduleDirect(Runnable runnable0) {
        runnable0.run();
        return k.e;
    }

    @Override  // v7.M
    public b scheduleDirect(Runnable runnable0, long v, TimeUnit timeUnit0) {
        throw new UnsupportedOperationException("This scheduler doesn\'t support delayed execution");
    }

    @Override  // v7.M
    public b schedulePeriodicallyDirect(Runnable runnable0, long v, long v1, TimeUnit timeUnit0) {
        throw new UnsupportedOperationException("This scheduler doesn\'t support periodic execution");
    }
}

