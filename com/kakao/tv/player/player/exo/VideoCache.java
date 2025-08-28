package com.kakao.tv.player.player.exo;

import android.content.Context;
import i4.x;
import i4.z;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u3.b;

@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0004"}, d2 = {"Lcom/kakao/tv/player/player/exo/VideoCache;", "", "()V", "Companion", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
public final class VideoCache {
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001A\u00020\u00062\u0006\u0010\u0005\u001A\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001A\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000BR\u0018\u0010\f\u001A\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000E¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000E"}, d2 = {"Lcom/kakao/tv/player/player/exo/VideoCache$Companion;", "", "<init>", "()V", "Landroid/content/Context;", "context", "Li4/z;", "getInstance", "(Landroid/content/Context;)Li4/z;", "", "maxCacheSize", "J", "simpleCache", "Li4/z;", "kakaotv-player-release"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }

        public final z getInstance(Context context0) {
            A.checkNotNullParameter(context0, "context");
            z z0 = VideoCache.simpleCache;
            if(z0 == null) {
                __monitor_enter(this);
                try {
                    x x0 = new x(0xA00000L);
                    File file0 = new File(context0.getCacheDir(), "media");
                    z z1 = VideoCache.simpleCache;
                    if(z1 == null) {
                        z1 = new z(file0, x0, new b(context0));
                        VideoCache.simpleCache = z1;
                    }
                    z0 = z1;
                }
                catch(Throwable throwable0) {
                    __monitor_exit(this);
                    throw throwable0;
                }
                __monitor_exit(this);
            }
            return z0;
        }
    }

    public static final Companion Companion = null;
    private static final long maxCacheSize = 0xA00000L;
    private static volatile z simpleCache;

    static {
        VideoCache.Companion = new Companion(null);
    }

    private VideoCache() {
        super();
    }

    public static final z getInstance(Context context0) {
        return VideoCache.Companion.getInstance(context0);
    }
}

