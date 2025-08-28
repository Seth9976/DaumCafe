package com.kakao.tv.player.network.concurrent;

import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.l;
import kotlin.n;

@Metadata(d1 = {"\u0000\u001C\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R!\u0010\n\u001A\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\t\u0010\u0003\u001A\u0004\b\u0007\u0010\bR!\u0010\u000E\u001A\u00020\u00048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000B\u0010\u0006\u0012\u0004\b\r\u0010\u0003\u001A\u0004\b\f\u0010\bR\u0014\u0010\u0010\u001A\u00020\u000F8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/kakao/tv/player/network/concurrent/KTVExecutors;", "", "<init>", "()V", "Ljava/util/concurrent/ExecutorService;", "io$delegate", "Lkotlin/l;", "getIo", "()Ljava/util/concurrent/ExecutorService;", "getIo$annotations", "io", "api$delegate", "getApi", "getApi$annotations", "api", "", "deviceCoreCount", "I", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVExecutors {
    public static final KTVExecutors INSTANCE;
    private static final l api$delegate;
    private static final int deviceCoreCount;
    private static final l io$delegate;

    static {
        KTVExecutors.INSTANCE = new KTVExecutors();
        KTVExecutors.io$delegate = n.lazy(KTVExecutors.io.2.INSTANCE);
        KTVExecutors.api$delegate = n.lazy(KTVExecutors.api.2.INSTANCE);
        KTVExecutors.deviceCoreCount = Runtime.getRuntime().availableProcessors();
    }

    private KTVExecutors() {
        super();
    }

    public static final int access$getDeviceCoreCount$p(KTVExecutors kTVExecutors0) {
        return KTVExecutors.deviceCoreCount;
    }

    public static final ExecutorService getApi() {
        return (ExecutorService)KTVExecutors.api$delegate.getValue();
    }

    public static void getApi$annotations() {
    }

    public static final ExecutorService getIo() {
        return (ExecutorService)KTVExecutors.io$delegate.getValue();
    }

    public static void getIo$annotations() {
    }
}

