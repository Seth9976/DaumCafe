package com.kakao.tv.player.network.concurrent;

import B.e;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001:\u0001\u0007B\u0015\u0012\u0006\u0010\u0002\u001A\u00020\u0003\u0012\u0006\u0010\u0004\u001A\u00020\u0005¢\u0006\u0002\u0010\u0006¨\u0006\b"}, d2 = {"Lcom/kakao/tv/player/network/concurrent/KTVThread;", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "name", "", "(Ljava/lang/Runnable;Ljava/lang/String;)V", "Factory", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class KTVThread extends Thread {
    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\r\u0012\u0006\u0010\u0002\u001A\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\b\u001A\u00020\t2\u0006\u0010\n\u001A\u00020\u000BH\u0016R\u000E\u0010\u0005\u001A\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\r"}, d2 = {"Lcom/kakao/tv/player/network/concurrent/KTVThread$Factory;", "Ljava/util/concurrent/ThreadFactory;", "name", "", "(Ljava/lang/String;)V", "namePrefix", "threadNumber", "Ljava/util/concurrent/atomic/AtomicInteger;", "newThread", "Ljava/lang/Thread;", "r", "Ljava/lang/Runnable;", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Factory implements ThreadFactory {
        @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"}, d2 = {"Lcom/kakao/tv/player/network/concurrent/KTVThread$Factory$Companion;", "", "()V", "poolNumber", "Ljava/util/concurrent/atomic/AtomicInteger;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
        public static final class Companion {
            private Companion() {
                super();
            }

            public Companion(s s0) {
                this();
            }
        }

        public static final Companion Companion;
        private final String namePrefix;
        private static final AtomicInteger poolNumber;
        private final AtomicInteger threadNumber;

        static {
            Factory.Companion = new Companion(null);
            Factory.poolNumber = new AtomicInteger(1);
        }

        public Factory(String s) {
            A.checkNotNullParameter(s, "name");
            super();
            this.threadNumber = new AtomicInteger(1);
            StringBuilder stringBuilder0 = e.x(s, "-pool-");
            stringBuilder0.append(Factory.poolNumber.getAndIncrement());
            stringBuilder0.append("-thread-");
            this.namePrefix = stringBuilder0.toString();
        }

        @Override
        public Thread newThread(Runnable runnable0) {
            A.checkNotNullParameter(runnable0, "r");
            return new KTVThread(runnable0, this.namePrefix + this.threadNumber.getAndIncrement());
        }
    }

    public KTVThread(Runnable runnable0, String s) {
        A.checkNotNullParameter(runnable0, "r");
        A.checkNotNullParameter(s, "name");
        super(runnable0, s);
        this.setPriority(10);
    }
}

