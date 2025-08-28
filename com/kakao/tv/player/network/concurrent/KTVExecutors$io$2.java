package com.kakao.tv.player.network.concurrent;

import U7.a;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001A\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "Ljava/util/concurrent/ExecutorService;", "invoke"}, k = 3, mv = {1, 4, 1})
final class KTVExecutors.io.2 extends Lambda implements a {
    public static final KTVExecutors.io.2 INSTANCE;

    static {
        KTVExecutors.io.2.INSTANCE = new KTVExecutors.io.2();
    }

    public KTVExecutors.io.2() {
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final ExecutorService invoke() {
        int v = KTVExecutors.access$getDeviceCoreCount$p(KTVExecutors.INSTANCE);
        return KTVThreadPoolExecutor.Companion.newFixedThreadExecutor("ktv-io", v);
    }
}

