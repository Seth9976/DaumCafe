package w3;

import android.os.Looper;
import com.google.android.exoplayer2.drm.DrmInitData;

public interface p {
    public static final p DUMMY;

    static {
        p.DUMMY = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    default n acquirePlaceholderSession(Looper looper0, int v) {
        return null;
    }

    n acquireSession(Looper arg1, DrmInitData arg2);

    boolean canAcquireSession(DrmInitData arg1);

    static p getDummyDrmSessionManager() {
        return p.DUMMY;
    }

    Class getExoMediaCryptoType(DrmInitData arg1);

    default void prepare() {
    }

    default void release() {
    }
}

