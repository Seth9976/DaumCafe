package com.kakao.tv.player.network.concurrent;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B=\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\u0006\u0010\u0005\u001A\u00020\u0004\u0012\u0006\u0010\u0006\u001A\u00020\u0004\u0012\u0006\u0010\b\u001A\u00020\u0007\u0012\u0006\u0010\n\u001A\u00020\t\u0012\f\u0010\r\u001A\b\u0012\u0004\u0012\u00020\f0\u000B¢\u0006\u0004\b\u000E\u0010\u000FJ!\u0010\u0014\u001A\u00020\u00132\u0006\u0010\u0010\u001A\u00020\f2\b\u0010\u0012\u001A\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/kakao/tv/player/network/concurrent/KTVThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "", "name", "", "corePoolSize", "maximumPoolSize", "", "keepAliveTime", "Ljava/util/concurrent/TimeUnit;", "unit", "Ljava/util/concurrent/BlockingQueue;", "Ljava/lang/Runnable;", "workQueue", "<init>", "(Ljava/lang/String;IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V", "r", "", "t", "Lkotlin/L;", "afterExecute", "(Ljava/lang/Runnable;Ljava/lang/Throwable;)V", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVThreadPoolExecutor extends ThreadPoolExecutor {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000E\u0010\u0003\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006J\u0016\u0010\u0007\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u00062\u0006\u0010\b\u001A\u00020\tJ\u000E\u0010\n\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006J\u000E\u0010\u000B\u001A\u00020\u00042\u0006\u0010\u0005\u001A\u00020\u0006¨\u0006\f"}, d2 = {"Lcom/kakao/tv/player/network/concurrent/KTVThreadPoolExecutor$Companion;", "", "()V", "newCachedThreadPool", "Ljava/util/concurrent/ExecutorService;", "name", "", "newFixedThreadExecutor", "threadCount", "", "newMultiThreadPool", "newSingleThreadExecutor", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final ExecutorService newCachedThreadPool(String s) {
            A.checkNotNullParameter(s, "name");
            return new KTVThreadPoolExecutor(s, 0, 0x7FFFFFFF, 60L, TimeUnit.SECONDS, new SynchronousQueue());
        }

        public final ExecutorService newFixedThreadExecutor(String s, int v) {
            A.checkNotNullParameter(s, "name");
            return new KTVThreadPoolExecutor(s, v, v, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }

        public final ExecutorService newMultiThreadPool(String s) {
            A.checkNotNullParameter(s, "name");
            return new KTVThreadPoolExecutor(s, 4, 4, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }

        public final ExecutorService newSingleThreadExecutor(String s) {
            A.checkNotNullParameter(s, "name");
            return new KTVThreadPoolExecutor(s, 1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }
    }

    public static final Companion Companion;

    static {
        KTVThreadPoolExecutor.Companion = new Companion(null);
    }

    public KTVThreadPoolExecutor(String s, int v, int v1, long v2, TimeUnit timeUnit0, BlockingQueue blockingQueue0) {
        A.checkNotNullParameter(s, "name");
        A.checkNotNullParameter(timeUnit0, "unit");
        A.checkNotNullParameter(blockingQueue0, "workQueue");
        super(v, v1, v2, timeUnit0, blockingQueue0, new Factory(s));
    }

    @Override
    public void afterExecute(Runnable runnable0, Throwable throwable0) {
        A.checkNotNullParameter(runnable0, "r");
        super.afterExecute(runnable0, throwable0);
        if(throwable0 == null && runnable0 instanceof Future) {
            try {
                if(((Future)runnable0).isDone()) {
                    ((Future)runnable0).get();
                }
            }
            catch(CancellationException | ExecutionException | InterruptedException unused_ex) {
            }
        }
    }
}

